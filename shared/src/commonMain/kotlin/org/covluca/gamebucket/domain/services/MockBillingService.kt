package org.covluca.gamebucket.domain.services

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MockBillingService : BillingService {
    private val _isPremium = MutableStateFlow(false)
    override val isPremium: StateFlow<Boolean> = _isPremium.asStateFlow()

    override suspend fun purchasePremium() {
        _isPremium.value = true
    }

    override suspend fun restorePurchases() {
        // Mock restore
    }
}
