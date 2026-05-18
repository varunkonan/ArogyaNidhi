package com.example.arogyanidhi.ui.schemes

import androidx.lifecycle.ViewModel
import com.example.arogyanidhi.domain.model.Scheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SchemeViewModel @Inject constructor() : ViewModel() {
    private val _schemes = MutableStateFlow<List<Scheme>>(listOf(
        Scheme(
            id = "1",
            name = "Ayushman Bharat (PM-JAY)",
            description = "The world's largest health insurance scheme, providing ₹5 lakh coverage per family annually for secondary and tertiary care hospitalization.",
            eligibilityCriteria = "Low-income households identified via SECC 2011, BPL card holders, and specific occupational categories.",
            benefits = "Cashless and paperless access to health services at empaneled public and private hospitals.",
            category = "Health"
        ),
        Scheme(
            id = "2",
            name = "PM Kisan Samman Nidhi",
            description = "Direct income support for farmer families to meet their domestic and agricultural needs.",
            eligibilityCriteria = "All landholding farmer families in India.",
            benefits = "₹6,000 per year provided in three equal installments directly to bank accounts.",
            category = "Agriculture"
        ),
        Scheme(
            id = "4",
            name = "Janani Suraksha Yojana (JSY)",
            description = "Safe motherhood intervention to promote institutional delivery among poor pregnant women.",
            eligibilityCriteria = "All pregnant women from BPL/SC/ST households delivering in government health centers.",
            benefits = "Cash assistance for institutional delivery and post-natal care.",
            category = "Health"
        ),
        Scheme(
            id = "11",
            name = "ABHA (Ayushman Bharat Health Account)",
            description = "A digital health ID that allows citizens to store and share their health records digitally with healthcare providers.",
            eligibilityCriteria = "All Indian citizens.",
            benefits = "Unique 14-digit health ID, seamless access to medical records, and digital consultation history.",
            category = "Health"
        ),
        Scheme(
            id = "12",
            name = "Pradhan Mantri Bhartiya Janaushadhi Pariyojana (PMBJP)",
            description = "Scheme to provide quality generic medicines at much lower prices than branded medicines.",
            eligibilityCriteria = "Available to all citizens via Janaushadhi Kendras.",
            benefits = "Saves 50% to 90% on medicine costs while ensuring WHO-GMP quality standards.",
            category = "Health"
        ),
        Scheme(
            id = "13",
            name = "Rashtriya Bal Swasthya Karyakram (RBSK)",
            description = "Health screening and early intervention services for children from birth to 18 years.",
            eligibilityCriteria = "Children (0-6 years) in rural areas and urban slums, and students in Government schools.",
            benefits = "Covers '4 Ds': Defects at birth, Deficiencies, Diseases, and Development delays including disabilities.",
            category = "Health"
        ),
        Scheme(
            id = "14",
            name = "Mission Indradhanush",
            description = "A health mission to ensure full immunization for children up to 2 years and pregnant women.",
            eligibilityCriteria = "Partially vaccinated or unvaccinated children and pregnant women.",
            benefits = "Vaccination against 12 vaccine-preventable diseases including Polio, Hepatitis B, and Measles.",
            category = "Health"
        ),
        Scheme(
            id = "15",
            name = "Nikshay Poshan Yojana",
            description = "Financial support for nutritional needs of Tuberculosis (TB) patients.",
            eligibilityCriteria = "All TB patients notified under the Nikshay portal.",
            benefits = "₹500 per month for the entire duration of TB treatment via Direct Benefit Transfer.",
            category = "Health"
        ),
        Scheme(
            id = "7",
            name = "PM Jeevan Jyoti Bima Yojana",
            description = "Low-cost life insurance scheme renewable every year.",
            eligibilityCriteria = "Individuals aged 18 to 50 years with a bank account.",
            benefits = "Life cover of ₹2 lakh in case of death for any reason.",
            category = "Insurance"
        ),
        Scheme(
            id = "8",
            name = "PM Suraksha Bima Yojana",
            description = "Affordable accidental insurance scheme.",
            eligibilityCriteria = "Individuals aged 18 to 70 years with a bank account.",
            benefits = "₹2 lakh for accidental death/total disability, ₹1 lakh for partial disability.",
            category = "Insurance"
        )
    ))
    val schemes: StateFlow<List<Scheme>> = _schemes.asStateFlow()
}
