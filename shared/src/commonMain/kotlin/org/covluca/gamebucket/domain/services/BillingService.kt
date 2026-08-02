package org.covluca.gamebucket.domain.services

import kotlinx.coroutines.flow.StateFlow

interface BillingService {
    val isPremium: StateFlow<Boolean>
    suspend fun purchasePremium()
    suspend fun restorePurchases()
}
