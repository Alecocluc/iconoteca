package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DensitySmall: ImageVector
    get() {
        if (_DensitySmall != null) {
            return _DensitySmall!!
        }
        _DensitySmall = ImageVector.Builder(
            name = "DensitySmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 820f)
                lineTo(840f, 820f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(120f, 633f)
                lineTo(120f, 573f)
                lineTo(840f, 573f)
                lineTo(840f, 633f)
                lineTo(120f, 633f)
                close()
                moveTo(120f, 387f)
                lineTo(120f, 327f)
                lineTo(840f, 327f)
                lineTo(840f, 387f)
                lineTo(120f, 387f)
                close()
                moveTo(120f, 140f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 140f)
                lineTo(120f, 140f)
                close()
            }
        }.build()
        return _DensitySmall!!
    }

@Suppress("ObjectPropertyName")
private var _DensitySmall: ImageVector? = null
