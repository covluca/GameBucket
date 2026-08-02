package org.covluca.gamebucket.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.covluca.gamebucket.domain.services.BillingService

class BillingViewModel(
    private val billingService: BillingService
) : ViewModel() {

    val isPremium: StateFlow<Boolean> = billingService.isPremium

    fun purchasePremium() {
        viewModelScope.launch {
            billingService.purchasePremium()
        }
    }

    fun restorePurchases() {
        viewModelScope.launch {
            billingService.restorePurchases()
        }
    }
}
