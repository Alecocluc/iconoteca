package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FamilyHistory: ImageVector
    get() {
        if (_FamilyHistory != null) {
            return _FamilyHistory!!
        }
        _FamilyHistory = ImageVector.Builder(
            name = "FamilyHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373.5f, 856.5f)
                quadTo(330f, 813f, 330f, 750f)
                quadTo(330f, 695f, 364.5f, 654.5f)
                quadTo(399f, 614f, 450f, 603f)
                lineTo(450f, 510f)
                lineTo(210f, 510f)
                lineTo(210f, 360f)
                lineTo(100f, 360f)
                lineTo(100f, 80f)
                lineTo(380f, 80f)
                lineTo(380f, 360f)
                lineTo(270f, 360f)
                lineTo(270f, 450f)
                lineTo(690f, 450f)
                lineTo(690f, 357f)
                quadTo(639f, 346f, 604.5f, 305.5f)
                quadTo(570f, 265f, 570f, 210f)
                quadTo(570f, 147f, 613.5f, 103.5f)
                quadTo(657f, 60f, 720f, 60f)
                quadTo(783f, 60f, 826.5f, 103.5f)
                quadTo(870f, 147f, 870f, 210f)
                quadTo(870f, 265f, 835.5f, 305.5f)
                quadTo(801f, 346f, 750f, 357f)
                lineTo(750f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 603f)
                quadTo(561f, 614f, 595.5f, 654.5f)
                quadTo(630f, 695f, 630f, 750f)
                quadTo(630f, 813f, 586.5f, 856.5f)
                quadTo(543f, 900f, 480f, 900f)
                quadTo(417f, 900f, 373.5f, 856.5f)
                close()
            }
        }.build()
        return _FamilyHistory!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyHistory: ImageVector? = null
