package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Skull: ImageVector
    get() {
        if (_Skull != null) {
            return _Skull!!
        }
        _Skull = ImageVector.Builder(
            name = "Skull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 620f)
                lineTo(540f, 620f)
                lineTo(480f, 500f)
                lineTo(420f, 620f)
                close()
                moveTo(340.09f, 500f)
                quadTo(369f, 500f, 389.5f, 479.41f)
                quadTo(410f, 458.82f, 410f, 429.91f)
                quadTo(410f, 401f, 389.41f, 380.5f)
                quadTo(368.82f, 360f, 339.91f, 360f)
                quadTo(311f, 360f, 290.5f, 380.59f)
                quadTo(270f, 401.18f, 270f, 430.09f)
                quadTo(270f, 459f, 290.59f, 479.5f)
                quadTo(311.18f, 500f, 340.09f, 500f)
                close()
                moveTo(620.09f, 500f)
                quadTo(649f, 500f, 669.5f, 479.41f)
                quadTo(690f, 458.82f, 690f, 429.91f)
                quadTo(690f, 401f, 669.41f, 380.5f)
                quadTo(648.82f, 360f, 619.91f, 360f)
                quadTo(591f, 360f, 570.5f, 380.59f)
                quadTo(550f, 401.18f, 550f, 430.09f)
                quadTo(550f, 459f, 570.59f, 479.5f)
                quadTo(591.18f, 500f, 620.09f, 500f)
                close()
                moveTo(240f, 880f)
                lineTo(240f, 710f)
                quadTo(204f, 694f, 174.5f, 667f)
                quadTo(145f, 640f, 124f, 604.5f)
                quadTo(103f, 569f, 91.5f, 527f)
                quadTo(80f, 485f, 80f, 440f)
                quadTo(80f, 282f, 192f, 181f)
                quadTo(304f, 80f, 480f, 80f)
                quadTo(656f, 80f, 768f, 181f)
                quadTo(880f, 282f, 880f, 440f)
                quadTo(880f, 485f, 868.5f, 527f)
                quadTo(857f, 569f, 836f, 604.5f)
                quadTo(815f, 640f, 785.5f, 667f)
                quadTo(756f, 694f, 720f, 710f)
                lineTo(720f, 880f)
                lineTo(600f, 880f)
                lineTo(600f, 760f)
                lineTo(540f, 760f)
                lineTo(540f, 880f)
                lineTo(420f, 880f)
                lineTo(420f, 760f)
                lineTo(360f, 760f)
                lineTo(360f, 880f)
                lineTo(240f, 880f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
