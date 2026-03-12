package com.app.productbrowsersample.shared.presentation.viewmodel

import com.app.productbrowsersample.shared.domain.usecase.GetCategoriesUseCase
import com.app.productbrowsersample.shared.domain.usecase.GetProductsByCategoryUseCase
import com.app.productbrowsersample.shared.domain.usecase.GetProductsUseCase
import com.app.productbrowsersample.shared.domain.repository.Category
import com.app.productbrowsersample.shared.domain.usecase.SearchProductsUseCase
import com.app.productbrowsersample.shared.presentation.state.ProductListState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getProductsByCategoryUseCase: GetProductsByCategoryUseCase,
    private val scope: CoroutineScope,
) {

    private val _state = MutableStateFlow<ProductListState>(ProductListState.Loading)
    val state: StateFlow<ProductListState> = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var searchJob: Job? = null
    private var loadJob: Job? = null
    private var loadMoreJob: Job? = null

    /** Cache for categories so they can be applied when state is still Loading (e.g. first load). */
    private val _loadedCategories = MutableStateFlow<List<Category>>(emptyList())

    init {
        loadProducts()
        loadCategories()
    }

    fun loadProducts() {
        loadJob?.cancel()
        loadMoreJob?.cancel()
        loadJob = scope.launch {
            _state.value = ProductListState.Loading
            getProductsUseCase(limit = PAGE_SIZE, skip = 0)
                .onSuccess { paged ->
                    val categories = (_state.value as? ProductListState.Success)?.categories
                        ?.takeIf { it.isNotEmpty() } ?: _loadedCategories.value
                    _state.value = ProductListState.Success(
                        products = paged.products,
                        categories = categories,
                        selectedCategory = null,
                        total = paged.total,
                        isLoadingMore = false,
                    )
                }
                .onFailure {
                    _state.value = ProductListState.Error(it.message ?: "Failed to load products")
                }
        }
    }

    fun loadMore() {
        val current = _state.value as? ProductListState.Success ?: return
        if (current.isLoadingMore || current.products.size >= current.total) return
        loadMoreJob?.cancel()
        loadMoreJob = scope.launch {
            _state.update {
                if (it is ProductListState.Success) it.copy(isLoadingMore = true) else it
            }
            getProductsUseCase(limit = PAGE_SIZE, skip = current.products.size)
                .onSuccess { paged ->
                    _state.update { state ->
                        if (state is ProductListState.Success) {
                            state.copy(
                                products = state.products + paged.products,
                                isLoadingMore = false,
                            )
                        } else state
                    }
                }
                .onFailure {
                    _state.update { state ->
                        if (state is ProductListState.Success) state.copy(isLoadingMore = false) else state
                    }
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()
        if (query.isBlank()) {
            loadProducts()
            return
        }
        searchJob = scope.launch {
            delay(DEBOUNCE_MS)
            val categories = (_state.value as? ProductListState.Success)?.categories
                ?.takeIf { it.isNotEmpty() } ?: _loadedCategories.value
            val selectedCategory = (_state.value as? ProductListState.Success)?.selectedCategory
            searchProductsUseCase(query)
                .onSuccess { products ->
                    _state.value = ProductListState.Success(
                        products = products,
                        categories = categories,
                        selectedCategory = selectedCategory,
                        total = products.size,
                        isLoadingMore = false,
                    )
                }
                .onFailure {
                    _state.value = ProductListState.Error(it.message ?: "Search failed")
                }
        }
    }

    fun onCategorySelected(categorySlug: String?) {
        if (categorySlug == null) {
            loadProducts()
            return
        }
        loadJob?.cancel()
        loadMoreJob?.cancel()
        val preservedCategories = (_state.value as? ProductListState.Success)?.categories
            ?.takeIf { it.isNotEmpty() } ?: _loadedCategories.value
        loadJob = scope.launch {
            _state.value = ProductListState.Loading
            getProductsByCategoryUseCase(categorySlug)
                .onSuccess { products ->
                    _state.value = ProductListState.Success(
                        products = products,
                        categories = preservedCategories,
                        selectedCategory = categorySlug,
                        total = products.size,
                        isLoadingMore = false,
                    )
                }
                .onFailure {
                    _state.value = ProductListState.Error(it.message ?: "Failed to load category")
                }
        }
    }

    private fun loadCategories() {
        scope.launch {
            getCategoriesUseCase().onSuccess { categories ->
                _loadedCategories.value = categories
                _state.update { current ->
                    when (current) {
                        is ProductListState.Success -> current.copy(categories = categories)
                        is ProductListState.Loading -> current
                        is ProductListState.Error -> current
                    }
                }
            }
        }
    }

    companion object {
        private const val PAGE_SIZE = 10
        private const val DEBOUNCE_MS = 300L
    }
}
