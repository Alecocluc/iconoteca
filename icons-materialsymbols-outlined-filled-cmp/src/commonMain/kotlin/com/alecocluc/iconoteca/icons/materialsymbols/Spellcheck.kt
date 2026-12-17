package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Spellcheck: ImageVector
    get() {
        if (_Spellcheck != null) {
            return _Spellcheck!!
        }
        _Spellcheck = ImageVector.Builder(
            name = "Spellcheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(563f, 880f)
                lineTo(404f, 721f)
                lineTo(446f, 679f)
                lineTo(563f, 796f)
                lineTo(803f, 556f)
                lineTo(845f, 598f)
                lineTo(563f, 880f)
                close()
                moveTo(120f, 648f)
                lineTo(320f, 121f)
                lineTo(386f, 121f)
                lineTo(586f, 648f)
                lineTo(519f, 648f)
                lineTo(465f, 506f)
                lineTo(238f, 506f)
                lineTo(184f, 648f)
                lineTo(120f, 648f)
                close()
                moveTo(257f, 448f)
                lineTo(446f, 448f)
                lineTo(354f, 194f)
                lineTo(349f, 194f)
                lineTo(257f, 448f)
                close()
            }
        }.build()
        return _Spellcheck!!
    }

@Suppress("ObjectPropertyName")
private var _Spellcheck: ImageVector? = null
