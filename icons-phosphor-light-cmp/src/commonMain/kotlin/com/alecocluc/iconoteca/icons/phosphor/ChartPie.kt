package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartPie: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(74.74f, 51.92f)
                lineTo(134f, 117.61f)
                verticalLineTo(38.2f)
                arcTo(90f, 90f, 0f, false, true, 202.74f, 77.92f)
                close()
                moveTo(122f, 38.2f)
                verticalLineToRelative(86.34f)
                lineTo(47.24f, 167.7f)
                arcTo(90f, 90f, 0f, false, true, 122f, 38.2f)
                close()
                moveTo(128f, 218f)
                arcToRelative(90f, 90f, 0f, false, true, -74.74f, -39.92f)
                lineTo(208.76f, 88.3f)
                arcTo(90f, 90f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _ChartPie!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPie: ImageVector? = null
