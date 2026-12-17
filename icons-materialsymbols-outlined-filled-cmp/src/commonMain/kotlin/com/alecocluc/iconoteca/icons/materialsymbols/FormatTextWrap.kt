package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatTextWrap: ImageVector
    get() {
        if (_FormatTextWrap != null) {
            return _FormatTextWrap!!
        }
        _FormatTextWrap = ImageVector.Builder(
            name = "FormatTextWrap",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 799f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 799f)
                lineTo(160f, 799f)
                close()
                moveTo(740f, 799f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 799f)
                lineTo(740f, 799f)
                close()
                moveTo(384f, 697f)
                lineTo(256f, 570f)
                lineTo(384f, 443f)
                lineTo(426f, 485f)
                lineTo(371f, 540f)
                lineTo(550f, 540f)
                quadTo(592f, 540f, 621f, 511f)
                quadTo(650f, 482f, 650f, 440f)
                quadTo(650f, 398f, 621f, 369f)
                quadTo(592f, 340f, 550f, 340f)
                lineTo(250f, 340f)
                lineTo(250f, 280f)
                lineTo(550f, 280f)
                quadTo(616f, 280f, 663f, 327f)
                quadTo(710f, 374f, 710f, 440f)
                quadTo(710f, 506f, 663f, 553f)
                quadTo(616f, 600f, 550f, 600f)
                lineTo(371f, 600f)
                lineTo(426f, 655f)
                lineTo(384f, 697f)
                close()
            }
        }.build()
        return _FormatTextWrap!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextWrap: ImageVector? = null
