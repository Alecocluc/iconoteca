package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChartDonut: ImageVector
    get() {
        if (_ChartDonut != null) {
            return _ChartDonut!!
        }
        _ChartDonut = ImageVector.Builder(
            name = "ChartDonut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.75f, 115.54f)
                arcTo(102.31f, 102.31f, 0f, false, true, 48.06f, 61.78f)
                arcToRelative(16f, 16f, 0f, false, true, 23.63f, -1.1f)
                lineTo(99.36f, 88.94f)
                arcToRelative(15.87f, 15.87f, 0f, false, true, 1.69f, 20.48f)
                horizontalLineToRelative(0f)
                arcToRelative(25.59f, 25.59f, 0f, false, false, -3.7f, 7.75f)
                arcTo(4f, 4f, 0f, false, true, 93.53f, 120f)
                horizontalLineTo(28.73f)
                arcTo(4f, 4f, 0f, false, true, 24.75f, 115.54f)
                close()
                moveTo(137.39f, 24.06f)
                arcTo(16f, 16f, 0f, false, false, 120f, 40f)
                verticalLineTo(80.67f)
                arcToRelative(15.86f, 15.86f, 0f, false, false, 13.25f, 15.76f)
                arcToRelative(32f, 32f, 0f, false, true, 5.41f, 61.76f)
                arcTo(4.06f, 4.06f, 0f, false, false, 136f, 162f)
                verticalLineToRelative(65.23f)
                arcToRelative(4f, 4f, 0f, false, false, 4.46f, 4f)
                arcTo(104.34f, 104.34f, 0f, false, false, 232f, 129.48f)
                curveTo(232.75f, 75.19f, 191.19f, 28.88f, 137.39f, 24.06f)
                close()
                moveToRelative(-20.14f, 134.1f)
                arcToRelative(32f, 32f, 0f, false, true, -19.4f, -19.42f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, -3.8f, -2.74f)
                horizontalLineTo(28.72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4.45f)
                arcToRelative(104.1f, 104.1f, 0f, false, false, 90.82f, 90.82f)
                arcToRelative(4f, 4f, 0f, false, false, 4.45f, -4f)
                verticalLineTo(162f)
                arcTo(4.05f, 4.05f, 0f, false, false, 117.25f, 158.16f)
                close()
            }
        }.build()
        return _ChartDonut!!
    }

@Suppress("ObjectPropertyName")
private var _ChartDonut: ImageVector? = null
