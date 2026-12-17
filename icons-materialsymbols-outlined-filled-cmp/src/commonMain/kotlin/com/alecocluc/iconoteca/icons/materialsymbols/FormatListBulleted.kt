package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatListBulleted: ImageVector
    get() {
        if (_FormatListBulleted != null) {
            return _FormatListBulleted!!
        }
        _FormatListBulleted = ImageVector.Builder(
            name = "FormatListBulleted",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 762f)
                lineTo(377f, 702f)
                lineTo(840f, 702f)
                lineTo(840f, 762f)
                lineTo(377f, 762f)
                close()
                moveTo(377f, 510f)
                lineTo(377f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(377f, 510f)
                close()
                moveTo(377f, 257f)
                lineTo(377f, 197f)
                lineTo(840f, 197f)
                lineTo(840f, 257f)
                lineTo(377f, 257f)
                close()
                moveTo(189f, 799f)
                quadTo(160.95f, 799f, 140.98f, 780f)
                quadTo(121f, 761f, 121f, 732.5f)
                quadTo(121f, 704f, 140.5f, 684.5f)
                quadTo(160f, 665f, 188.5f, 665f)
                quadTo(217f, 665f, 236f, 684.98f)
                quadTo(255f, 704.95f, 255f, 733f)
                quadTo(255f, 760.23f, 235.61f, 779.61f)
                quadTo(216.23f, 799f, 189f, 799f)
                close()
                moveTo(189f, 547f)
                quadTo(160.95f, 547f, 140.98f, 527.5f)
                quadTo(121f, 508f, 121f, 480f)
                quadTo(121f, 452f, 140.98f, 432.5f)
                quadTo(160.95f, 413f, 189f, 413f)
                quadTo(216.23f, 413f, 235.61f, 432.5f)
                quadTo(255f, 452f, 255f, 480f)
                quadTo(255f, 508f, 235.61f, 527.5f)
                quadTo(216.23f, 547f, 189f, 547f)
                close()
                moveTo(140.5f, 274.5f)
                quadTo(121f, 255f, 121f, 227f)
                quadTo(121f, 199f, 140.5f, 179.5f)
                quadTo(160f, 160f, 188f, 160f)
                quadTo(216f, 160f, 235.5f, 179.5f)
                quadTo(255f, 199f, 255f, 227f)
                quadTo(255f, 255f, 235.5f, 274.5f)
                quadTo(216f, 294f, 188f, 294f)
                quadTo(160f, 294f, 140.5f, 274.5f)
                close()
            }
        }.build()
        return _FormatListBulleted!!
    }

@Suppress("ObjectPropertyName")
private var _FormatListBulleted: ImageVector? = null
