package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TrendingUp: ImageVector
    get() {
        if (_TrendingUp != null) {
            return _TrendingUp!!
        }
        _TrendingUp = ImageVector.Builder(
            name = "TrendingUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(123f, 720f)
                lineTo(80f, 677f)
                lineTo(372f, 386f)
                lineTo(539f, 553f)
                lineTo(780f, 312f)
                lineTo(653f, 312f)
                lineTo(653f, 252f)
                lineTo(880f, 252f)
                lineTo(880f, 479f)
                lineTo(821f, 479f)
                lineTo(821f, 356f)
                lineTo(538f, 639f)
                lineTo(371f, 472f)
                lineTo(123f, 720f)
                close()
            }
        }.build()
        return _TrendingUp!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingUp: ImageVector? = null
