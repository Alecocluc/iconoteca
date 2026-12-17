package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.YoutubeLogo: ImageVector
    get() {
        if (_YoutubeLogo != null) {
            return _YoutubeLogo!!
        }
        _YoutubeLogo = ImageVector.Builder(
            name = "YoutubeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.22f, 124.67f)
                lineToRelative(-48f, -32f)
                arcTo(4f, 4f, 0f, false, false, 108f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.11f, 3.53f)
                arcToRelative(4f, 4f, 0f, false, false, 4.11f, -0.2f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.66f)
                close()
                moveTo(116f, 152.53f)
                verticalLineTo(103.47f)
                lineTo(152.79f, 128f)
                close()
                moveToRelative(114.46f, -82f)
                arcTo(20f, 20f, 0f, false, false, 218.4f, 56.85f)
                curveTo(184.6f, 43.79f, 130.27f, 44f, 128f, 44f)
                reflectiveCurveTo(71.4f, 43.79f, 37.6f, 56.85f)
                arcTo(20f, 20f, 0f, false, false, 25.54f, 70.52f)
                curveTo(23f, 80.27f, 20f, 98.16f, 20f, 128f)
                reflectiveCurveToRelative(3f, 47.73f, 5.54f, 57.48f)
                arcTo(20f, 20f, 0f, false, false, 37.6f, 199.15f)
                curveTo(71.4f, 212.21f, 125.73f, 212f, 128f, 212f)
                horizontalLineToRelative(0.71f)
                curveToRelative(6.89f, 0f, 57.58f, -0.43f, 89.72f, -12.85f)
                arcToRelative(20f, 20f, 0f, false, false, 12.06f, -13.67f)
                curveTo(233f, 175.72f, 236f, 157.84f, 236f, 128f)
                reflectiveCurveTo(233f, 80.27f, 230.46f, 70.52f)
                close()
                moveToRelative(-7.74f, 113f)
                arcToRelative(12f, 12f, 0f, false, true, -7.21f, 8.22f)
                curveTo(183.14f, 204.19f, 128.57f, 204f, 128f, 204f)
                reflectiveCurveToRelative(-55.11f, 0.19f, -87.48f, -12.31f)
                arcToRelative(12f, 12f, 0f, false, true, -7.21f, -8.22f)
                curveTo(30.87f, 174.17f, 28f, 157f, 28f, 128f)
                reflectiveCurveToRelative(2.87f, -46.17f, 5.28f, -55.47f)
                arcToRelative(12f, 12f, 0f, false, true, 7.21f, -8.22f)
                curveTo(72.86f, 51.81f, 127.43f, 52f, 128f, 52f)
                reflectiveCurveToRelative(55.11f, -0.2f, 87.48f, 12.31f)
                arcToRelative(12f, 12f, 0f, false, true, 7.21f, 8.22f)
                curveTo(225.13f, 81.83f, 228f, 99f, 228f, 128f)
                reflectiveCurveTo(225.13f, 174.17f, 222.72f, 183.47f)
                close()
            }
        }.build()
        return _YoutubeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeLogo: ImageVector? = null
