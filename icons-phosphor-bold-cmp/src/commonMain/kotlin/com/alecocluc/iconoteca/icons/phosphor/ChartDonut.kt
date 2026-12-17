package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartDonut: ImageVector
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
                moveTo(137.75f, 20.08f)
                arcTo(20f, 20f, 0f, false, false, 116f, 40f)
                verticalLineTo(80.67f)
                arcToRelative(19.83f, 19.83f, 0f, false, false, 16.6f, 19.7f)
                arcTo(28f, 28f, 0f, false, true, 126f, 155.93f)
                arcTo(28.3f, 28.3f, 0f, false, true, 100f, 129.47f)
                curveToRelative(-0.37f, -7.28f, 1.06f, -13.25f, 4.27f, -17.73f)
                horizontalLineToRelative(0f)
                arcToRelative(19.88f, 19.88f, 0f, false, false, -2.13f, -25.64f)
                lineTo(74.61f, 57.94f)
                lineToRelative(-0.09f, -0.09f)
                arcTo(20f, 20f, 0f, false, false, 45f, 59.22f)
                arcTo(107.62f, 107.62f, 0f, false, false, 52.17f, 204.9f)
                arcTo(107.21f, 107.21f, 0f, false, false, 128f, 236f)
                horizontalLineToRelative(1.55f)
                arcTo(108.32f, 108.32f, 0f, false, false, 236f, 129.53f)
                curveTo(236.77f, 73.16f, 193.62f, 25.08f, 137.75f, 20.08f)
                close()
                moveTo(60.69f, 78f)
                lineToRelative(22.19f, 22.66f)
                arcTo(47.76f, 47.76f, 0f, false, false, 77.08f, 116f)
                horizontalLineTo(44.87f)
                arcTo(82.31f, 82.31f, 0f, false, true, 60.69f, 78f)
                close()
                moveTo(44.86f, 140f)
                horizontalLineTo(77.39f)
                arcTo(52f, 52f, 0f, false, false, 116f, 178.6f)
                verticalLineToRelative(32.55f)
                arcTo(84f, 84f, 0f, false, true, 44.86f, 140f)
                close()
                moveTo(140f, 211.11f)
                verticalLineTo(178.62f)
                arcTo(51.53f, 51.53f, 0f, false, false, 163.46f, 166f)
                arcTo(52f, 52f, 0f, false, false, 140f, 77.39f)
                verticalLineTo(44.5f)
                curveToRelative(41.29f, 5.93f, 72.58f, 42.3f, 72f, 84.7f)
                curveTo(211.42f, 170.56f, 180f, 205.25f, 140f, 211.11f)
                close()
            }
        }.build()
        return _ChartDonut!!
    }

@Suppress("ObjectPropertyName")
private var _ChartDonut: ImageVector? = null
