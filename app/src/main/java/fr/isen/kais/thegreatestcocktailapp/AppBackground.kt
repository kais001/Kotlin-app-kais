package fr.isen.kais.thegreatestcocktailapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import fr.isen.kais.thegreatestcocktailapp.ui.theme.DarkBg
import fr.isen.kais.thegreatestcocktailapp.ui.theme.DeepPurple
import fr.isen.kais.thegreatestcocktailapp.ui.theme.NeonPink
import fr.isen.kais.thegreatestcocktailapp.ui.theme.OrangeGlow

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        DarkBg,
                        DeepPurple,
                        NeonPink,
                        OrangeGlow,
                        DarkBg
                    )
                )
            )
    ) {
        content()
    }
}