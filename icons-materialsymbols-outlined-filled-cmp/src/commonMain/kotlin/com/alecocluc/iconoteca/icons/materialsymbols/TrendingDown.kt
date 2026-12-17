package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TrendingDown: ImageVector
    get() {
        if (_TrendingDown != null) {
            return _TrendingDown!!
        }
        _TrendingDown = ImageVector.Builder(
            name = "TrendingDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(653f, 720f)
                lineTo(653f, 660f)
                lineTo(780f, 660f)
                lineTo(539f, 419f)
                lineTo(372f, 586f)
                lineTo(80f, 295f)
                lineTo(123f, 252f)
                lineTo(371f, 500f)
                lineTo(538f, 333f)
                lineTo(821f, 616f)
                lineTo(821f, 493f)
                lineTo(880f, 493f)
                lineTo(880f, 720f)
                lineTo(653f, 720f)
                close()
            }
        }.build()
        return _TrendingDown!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingDown: ImageVector? = null
