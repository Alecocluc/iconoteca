package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MaskHappy: ImageVector
    get() {
        if (_MaskHappy != null) {
            return _MaskHappy!!
        }
        _MaskHappy = ImageVector.Builder(
            name = "MaskHappy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.47f, 124f)
                arcToRelative(6f, 6f, 0f, true, true, -8.94f, 8f)
                curveToRelative(-3.06f, -3.42f, -9.74f, -6f, -15.53f, -6f)
                reflectiveCurveToRelative(-12.47f, 2.58f, -15.53f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, -8.94f, -8f)
                curveToRelative(5.35f, -6f, 15.19f, -10f, 24.47f, -10f)
                reflectiveCurveTo(183.12f, 118f, 188.47f, 124f)
                close()
                moveToRelative(-80.94f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 8.94f, -8f)
                curveToRelative(-5.35f, -6f, -15.19f, -10f, -24.47f, -10f)
                reflectiveCurveToRelative(-19.12f, 4f, -24.47f, 10f)
                arcToRelative(6f, 6f, 0f, true, false, 8.94f, 8f)
                curveToRelative(3.06f, -3.42f, 9.74f, -6f, 15.53f, -6f)
                reflectiveCurveTo(104.47f, 128.58f, 107.53f, 132f)
                close()
                moveToRelative(58.73f, 31.43f)
                arcToRelative(6f, 6f, 0f, false, false, -8.46f, 0.67f)
                arcToRelative(38.89f, 38.89f, 0f, false, true, -59.6f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, -9.13f, 7.79f)
                arcToRelative(50.9f, 50.9f, 0f, false, false, 77.86f, 0f)
                arcTo(6f, 6f, 0f, false, false, 166.26f, 163.43f)
                close()
                moveTo(222f, 48f)
                verticalLineToRelative(55.77f)
                curveToRelative(0f, 35.45f, -9.53f, 68.86f, -26.83f, 94.06f)
                curveTo(177.4f, 223.74f, 153.54f, 238f, 128f, 238f)
                reflectiveCurveToRelative(-49.4f, -14.26f, -67.17f, -40.16f)
                curveTo(43.53f, 172.64f, 34f, 139.23f, 34f, 103.78f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 53.06f, 35f)
                curveTo(67.25f, 40.46f, 95.86f, 49.7f, 128f, 49.7f)
                reflectiveCurveTo(188.75f, 40.46f, 202.94f, 35f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -0.87f, -1.66f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, -1.85f, -0.21f)
                curveTo(192.31f, 52f, 162.1f, 61.7f, 128f, 61.7f)
                reflectiveCurveTo(63.69f, 52f, 48.72f, 46.14f)
                arcToRelative(2f, 2f, 0f, false, false, -1.85f, 0.21f)
                arcTo(2f, 2f, 0f, false, false, 46f, 48f)
                verticalLineToRelative(55.76f)
                curveTo(46f, 171.17f, 82.79f, 226f, 128f, 226f)
                reflectiveCurveToRelative(82f, -54.83f, 82f, -122.22f)
                close()
            }
        }.build()
        return _MaskHappy!!
    }

@Suppress("ObjectPropertyName")
private var _MaskHappy: ImageVector? = null
