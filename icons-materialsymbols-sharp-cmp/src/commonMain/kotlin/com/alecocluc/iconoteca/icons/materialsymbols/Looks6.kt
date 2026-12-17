package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Looks6: ImageVector
    get() {
        if (_Looks6 != null) {
            return _Looks6!!
        }
        _Looks6 = ImageVector.Builder(
            name = "Looks6",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(425f, 448f)
                lineTo(425f, 337f)
                lineTo(552f, 337f)
                lineTo(552f, 277f)
                lineTo(365f, 277f)
                lineTo(365f, 683f)
                lineTo(595f, 683f)
                lineTo(595f, 448f)
                lineTo(425f, 448f)
                close()
                moveTo(425f, 508f)
                lineTo(535f, 508f)
                lineTo(535f, 623f)
                lineTo(425f, 623f)
                lineTo(425f, 508f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Looks6!!
    }

@Suppress("ObjectPropertyName")
private var _Looks6: ImageVector? = null
