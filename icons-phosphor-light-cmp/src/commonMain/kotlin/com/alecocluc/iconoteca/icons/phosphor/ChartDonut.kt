package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartDonut: ImageVector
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
                moveTo(137.21f, 26.05f)
                arcTo(14f, 14f, 0f, false, false, 122f, 40f)
                verticalLineTo(80.67f)
                arcToRelative(13.86f, 13.86f, 0f, false, false, 11.58f, 13.78f)
                arcToRelative(34f, 34f, 0f, true, true, -39.53f, 35.33f)
                curveToRelative(-0.44f, -8.68f, 1.37f, -15.92f, 5.38f, -21.53f)
                horizontalLineToRelative(0f)
                arcToRelative(13.87f, 13.87f, 0f, false, false, -1.5f, -17.91f)
                lineTo(70.28f, 62.1f)
                arcToRelative(14f, 14f, 0f, false, false, -20.69f, 1f)
                arcToRelative(101.62f, 101.62f, 0f, false, false, 6.79f, 137.57f)
                arcTo(101.29f, 101.29f, 0f, false, false, 128f, 230f)
                horizontalLineToRelative(1.46f)
                arcTo(102.31f, 102.31f, 0f, false, false, 230f, 129.45f)
                curveTo(230.73f, 76.2f, 190f, 30.78f, 137.21f, 26.05f)
                close()
                moveTo(58.81f, 70.74f)
                arcTo(2.06f, 2.06f, 0f, false, true, 60.29f, 70f)
                horizontalLineToRelative(0.09f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, 1.37f, 0.54f)
                lineTo(89.4f, 98.78f)
                arcToRelative(2f, 2f, 0f, false, true, 0.27f, 2.49f)
                arcTo(41.83f, 41.83f, 0f, false, false, 82.23f, 122f)
                horizontalLineToRelative(-44f)
                arcTo(88.42f, 88.42f, 0f, false, true, 58.81f, 70.74f)
                close()
                moveTo(38.22f, 134f)
                horizontalLineTo(82.4f)
                arcTo(46f, 46f, 0f, false, false, 122f, 173.61f)
                verticalLineToRelative(44.17f)
                arcTo(89.93f, 89.93f, 0f, false, true, 38.22f, 134f)
                close()
                moveToRelative(153.34f, 57.56f)
                arcTo(89.48f, 89.48f, 0f, false, true, 134f, 217.79f)
                verticalLineTo(173.62f)
                arcToRelative(45.53f, 45.53f, 0f, false, false, 25.36f, -12f)
                arcToRelative(46f, 46f, 0f, false, false, -23.83f, -79f)
                arcTo(1.93f, 1.93f, 0f, false, true, 134f, 80.67f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 0.66f, -1.5f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 1.48f, -0.5f)
                curveToRelative(46.55f, 4.17f, 82.51f, 44.26f, 81.85f, 91.27f)
                arcTo(89.44f, 89.44f, 0f, false, true, 191.56f, 191.56f)
                close()
            }
        }.build()
        return _ChartDonut!!
    }

@Suppress("ObjectPropertyName")
private var _ChartDonut: ImageVector? = null
