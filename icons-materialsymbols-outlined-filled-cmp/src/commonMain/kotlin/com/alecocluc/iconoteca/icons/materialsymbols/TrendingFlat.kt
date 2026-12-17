package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TrendingFlat: ImageVector
    get() {
        if (_TrendingFlat != null) {
            return _TrendingFlat!!
        }
        _TrendingFlat = ImageVector.Builder(
            name = "TrendingFlat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(702f, 659f)
                lineTo(659f, 617f)
                lineTo(765f, 511f)
                lineTo(120f, 511f)
                lineTo(120f, 451f)
                lineTo(766f, 451f)
                lineTo(660f, 345f)
                lineTo(702f, 303f)
                lineTo(880f, 481f)
                lineTo(702f, 659f)
                close()
            }
        }.build()
        return _TrendingFlat!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingFlat: ImageVector? = null
