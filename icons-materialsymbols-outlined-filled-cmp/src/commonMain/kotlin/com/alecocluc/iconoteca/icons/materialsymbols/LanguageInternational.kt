package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LanguageInternational: ImageVector
    get() {
        if (_LanguageInternational != null) {
            return _LanguageInternational!!
        }
        _LanguageInternational = ImageVector.Builder(
            name = "LanguageInternational",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 640f)
                lineTo(40f, 320f)
                lineTo(100f, 320f)
                lineTo(100f, 640f)
                lineTo(40f, 640f)
                close()
                moveTo(170f, 640f)
                lineTo(170f, 320f)
                lineTo(234f, 320f)
                lineTo(371f, 561f)
                lineTo(350f, 570f)
                lineTo(350f, 320f)
                lineTo(410f, 320f)
                lineTo(410f, 640f)
                lineTo(350f, 640f)
                lineTo(215f, 403f)
                lineTo(230f, 402f)
                lineTo(230f, 640f)
                lineTo(170f, 640f)
                close()
                moveTo(540f, 640f)
                lineTo(540f, 380f)
                lineTo(450f, 380f)
                lineTo(450f, 320f)
                lineTo(690f, 320f)
                lineTo(690f, 380f)
                lineTo(600f, 380f)
                lineTo(600f, 640f)
                lineTo(540f, 640f)
                close()
                moveTo(730f, 640f)
                lineTo(730f, 320f)
                lineTo(790f, 320f)
                lineTo(790f, 580f)
                lineTo(920f, 580f)
                lineTo(920f, 640f)
                lineTo(730f, 640f)
                close()
            }
        }.build()
        return _LanguageInternational!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageInternational: ImageVector? = null
