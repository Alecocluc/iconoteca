package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DiagonalLine: ImageVector
    get() {
        if (_DiagonalLine != null) {
            return _DiagonalLine!!
        }
        _DiagonalLine = ImageVector.Builder(
            name = "DiagonalLine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(768.47f, 880f)
                quadTo(722f, 880f, 689f, 847.33f)
                quadTo(656f, 814.67f, 656f, 768f)
                quadTo(656f, 752.95f, 659.5f, 738.98f)
                quadTo(663f, 725f, 670f, 713f)
                lineTo(247f, 289f)
                quadTo(235f, 296f, 221.02f, 300f)
                quadTo(207.05f, 304f, 192f, 304f)
                quadTo(146f, 304f, 113f, 271f)
                quadTo(80f, 238f, 80f, 192f)
                quadTo(80f, 146f, 112.53f, 113f)
                quadTo(145.06f, 80f, 191.53f, 80f)
                quadTo(238f, 80f, 271f, 112.67f)
                quadTo(304f, 145.33f, 304f, 192f)
                quadTo(304f, 207.05f, 300f, 221.03f)
                quadTo(296f, 235f, 289f, 247f)
                lineTo(712f, 671f)
                quadTo(724f, 664f, 738f, 660f)
                quadTo(752f, 656f, 768f, 656f)
                quadTo(814.67f, 656f, 847.33f, 688.53f)
                quadTo(880f, 721.06f, 880f, 767.53f)
                quadTo(880f, 814f, 847.47f, 847f)
                quadTo(814.94f, 880f, 768.47f, 880f)
                close()
            }
        }.build()
        return _DiagonalLine!!
    }

@Suppress("ObjectPropertyName")
private var _DiagonalLine: ImageVector? = null
