package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Equal: ImageVector
    get() {
        if (_Equal != null) {
            return _Equal!!
        }
        _Equal = ImageVector.Builder(
            name = "Equal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 670f)
                quadTo(189.17f, 670f, 174.58f, 655.38f)
                quadTo(160f, 640.76f, 160f, 619.88f)
                quadTo(160f, 599f, 174.58f, 584.5f)
                quadTo(189.17f, 570f, 210f, 570f)
                lineTo(750f, 570f)
                quadTo(770.83f, 570f, 785.42f, 584.62f)
                quadTo(800f, 599.24f, 800f, 620.12f)
                quadTo(800f, 641f, 785.42f, 655.5f)
                quadTo(770.83f, 670f, 750f, 670f)
                lineTo(210f, 670f)
                close()
                moveTo(210f, 390f)
                quadTo(189.17f, 390f, 174.58f, 375.38f)
                quadTo(160f, 360.76f, 160f, 339.88f)
                quadTo(160f, 319f, 174.58f, 304.5f)
                quadTo(189.17f, 290f, 210f, 290f)
                lineTo(750f, 290f)
                quadTo(770.83f, 290f, 785.42f, 304.62f)
                quadTo(800f, 319.24f, 800f, 340.12f)
                quadTo(800f, 361f, 785.42f, 375.5f)
                quadTo(770.83f, 390f, 750f, 390f)
                lineTo(210f, 390f)
                close()
            }
        }.build()
        return _Equal!!
    }

@Suppress("ObjectPropertyName")
private var _Equal: ImageVector? = null
