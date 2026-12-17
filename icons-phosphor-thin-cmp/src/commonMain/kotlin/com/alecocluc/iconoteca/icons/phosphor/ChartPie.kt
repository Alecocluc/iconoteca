package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartPie: ImageVector
    get() {
        if (_ChartPie != null) {
            return _ChartPie!!
        }
        _ChartPie = ImageVector.Builder(
            name = "ChartPie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(77.58f, 50.59f)
                lineTo(132f, 121.07f)
                verticalLineToRelative(-85f)
                arcTo(92.07f, 92.07f, 0f, false, true, 205.58f, 78.59f)
                close()
                moveTo(124f, 36.09f)
                verticalLineToRelative(89.6f)
                lineTo(46.42f, 170.48f)
                arcTo(92f, 92f, 0f, false, true, 124f, 36.09f)
                close()
                moveTo(128f, 220f)
                arcToRelative(92f, 92f, 0f, false, true, -77.58f, -42.59f)
                lineTo(209.58f, 85.52f)
                arcTo(92f, 92f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _ChartPie!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPie: ImageVector? = null
