package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AreaChart: ImageVector
    get() {
        if (_AreaChart != null) {
            return _AreaChart!!
        }
        _AreaChart = ImageVector.Builder(
            name = "AreaChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(529f, 160f)
                lineTo(680f, 280f)
                lineTo(780f, 280f)
                quadTo(804.75f, 280f, 822.38f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                lineTo(120f, 340f)
                quadTo(120f, 321.38f, 136.5f, 313.19f)
                quadTo(153f, 305f, 168f, 316f)
                lineTo(280f, 400f)
                lineTo(443f, 172f)
                quadTo(458f, 150.63f, 483.5f, 146.82f)
                quadTo(509f, 143f, 529f, 160f)
                close()
                moveTo(180f, 400f)
                lineTo(180f, 594f)
                lineTo(324f, 709f)
                lineTo(484f, 488f)
                lineTo(780f, 719f)
                lineTo(780f, 340f)
                lineTo(659f, 340f)
                lineTo(492f, 206f)
                lineTo(294f, 485f)
                lineTo(180f, 400f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
