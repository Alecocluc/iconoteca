package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MaskSad: ImageVector
    get() {
        if (_MaskSad != null) {
            return _MaskSad!!
        }
        _MaskSad = ImageVector.Builder(
            name = "MaskSad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157f, 187.32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.32f, 1.67f)
                curveToRelative(-6.67f, -4.43f, -12.19f, -7f, -20.68f, -7f)
                reflectiveCurveToRelative(-14f, 2.56f, -20.68f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, -6.64f, -10f)
                curveToRelative(8.13f, -5.4f, 15.88f, -9f, 27.32f, -9f)
                reflectiveCurveToRelative(19.19f, 3.6f, 27.32f, 9f)
                arcTo(6f, 6f, 0f, false, true, 157f, 187.32f)
                close()
                moveTo(179.53f, 116f)
                curveToRelative(-3.06f, 3.42f, -9.74f, 6f, -15.53f, 6f)
                reflectiveCurveToRelative(-12.47f, -2.58f, -15.53f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, -8.94f, 8f)
                curveToRelative(5.35f, 6f, 15.19f, 10f, 24.47f, 10f)
                reflectiveCurveToRelative(19.12f, -4f, 24.47f, -10f)
                arcToRelative(6f, 6f, 0f, true, false, -8.94f, -8f)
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
                arcToRelative(2f, 2f, 0f, false, false, -2.72f, -1.87f)
                curveTo(192.31f, 52f, 162.1f, 61.7f, 128f, 61.7f)
                reflectiveCurveTo(63.69f, 52f, 48.72f, 46.14f)
                arcToRelative(2f, 2f, 0f, false, false, -1.85f, 0.21f)
                arcTo(2f, 2f, 0f, false, false, 46f, 48f)
                verticalLineToRelative(55.76f)
                curveTo(46f, 171.17f, 82.79f, 226f, 128f, 226f)
                reflectiveCurveToRelative(82f, -54.83f, 82f, -122.22f)
                close()
                moveToRelative(-93.53f, 76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.94f, -8f)
                curveToRelative(-3.06f, 3.42f, -9.74f, 6f, -15.53f, 6f)
                reflectiveCurveToRelative(-12.47f, -2.58f, -15.53f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, -8.94f, 8f)
                curveToRelative(5.35f, 6f, 15.19f, 10f, 24.47f, 10f)
                reflectiveCurveTo(111.12f, 130f, 116.47f, 124f)
                close()
            }
        }.build()
        return _MaskSad!!
    }

@Suppress("ObjectPropertyName")
private var _MaskSad: ImageVector? = null
