package com.example.arogyanidhi.ui.eligibility

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arogyanidhi.domain.model.EligibilityData
import com.example.arogyanidhi.domain.model.Scheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EligibilityViewModel @Inject constructor() : ViewModel() {

    private val _eligibilityData = MutableStateFlow(EligibilityData())
    val eligibilityData: StateFlow<EligibilityData> = _eligibilityData.asStateFlow()

    private val _eligibleSchemes = MutableStateFlow<List<Scheme>>(emptyList())
    val eligibleSchemes: StateFlow<List<Scheme>> = _eligibleSchemes.asStateFlow()

    fun updateIncome(income: Double) {
        _eligibilityData.value = _eligibilityData.value.copy(income = income)
    }

    fun updateOccupation(occupation: String) {
        _eligibilityData.value = _eligibilityData.value.copy(occupation = occupation)
    }

    fun updateBpl(isBpl: Boolean) {
        _eligibilityData.value = _eligibilityData.value.copy(isBpl = isBpl)
    }

    fun updateBplCardType(cardType: String) {
        _eligibilityData.value = _eligibilityData.value.copy(bplCardType = cardType)
    }

    fun updateFamilySize(size: Int) {
        _eligibilityData.value = _eligibilityData.value.copy(familySize = size)
    }

    fun checkEligibility() {
        viewModelScope.launch {
            val data = _eligibilityData.value
            val schemes = mutableListOf<Scheme>()
            
            // Ayushman Bharat
            if (data.income <= 250000 || data.isBpl || data.occupation == "Labour") {
                schemes.add(Scheme(id = "1", name = "Ayushman Bharat (PM-JAY)", description = "₹5 Lakh health coverage per family per year."))
            }
            
            // PM Kisan
            if (data.occupation == "Farmer") {
                schemes.add(Scheme(id = "2", name = "PM Kisan Samman Nidhi", description = "₹6,000 annual income support for farmers."))
            }

            // AAY/BPL specific
            if (data.isBpl) {
                schemes.add(Scheme(id = "4", name = "Janani Suraksha Yojana (JSY)", description = "Financial assistance for institutional delivery for BPL families."))
                if (data.bplCardType == "Antyodaya Anna Yojana (AAY)") {
                    schemes.add(Scheme(id = "16", name = "AAY Food Security", description = "Highly subsidized food grains (35kg/family)."))
                }
            }

            // Universal Schemes
            schemes.add(Scheme(id = "11", name = "ABHA Health Account", description = "Digital health ID to store and access your medical records anywhere."))
            schemes.add(Scheme(id = "12", name = "PM Janaushadhi Pariyojana", description = "High-quality generic medicines at 50-90% lower prices."))

            _eligibleSchemes.value = schemes
        }
    }
}
