package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.YoutubeLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(226.59f, 71.53f)
                arcToRelative(16f, 16f, 0f, false, false, -9.63f, -11f)
                curveTo(183.48f, 47.65f, 128f, 48f, 128f, 48f)
                reflectiveCurveToRelative(-55.48f, -0.35f, -89f, 12.58f)
                arcToRelative(16f, 16f, 0f, false, false, -9.63f, 11f)
                curveTo(27.07f, 80.54f, 24f, 98.09f, 24f, 128f)
                reflectiveCurveToRelative(3.07f, 47.46f, 5.41f, 56.47f)
                arcTo(16f, 16f, 0f, false, false, 39f, 195.42f)
                curveTo(72.52f, 208.35f, 128f, 208f, 128f, 208f)
                reflectiveCurveToRelative(55.48f, 0.35f, 89f, -12.58f)
                arcToRelative(16f, 16f, 0f, false, false, 9.63f, -10.95f)
                curveToRelative(2.34f, -9f, 5.41f, -26.56f, 5.41f, -56.47f)
                reflectiveCurveTo(228.93f, 80.54f, 226.59f, 71.53f)
                close()
                moveTo(112f, 160f)
                verticalLineTo(96f)
                lineToRelative(48f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.44f, 121.34f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 104f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(120f, 145.05f)
                verticalLineTo(111f)
                lineToRelative(25.58f, 17f)
                close()
                moveTo(234.33f, 69.52f)
                arcToRelative(24f, 24f, 0f, false, false, -14.49f, -16.4f)
                curveTo(185.56f, 39.88f, 131f, 40f, 128f, 40f)
                reflectiveCurveToRelative(-57.56f, -0.12f, -91.84f, 13.12f)
                arcToRelative(24f, 24f, 0f, false, false, -14.49f, 16.4f)
                curveTo(19.08f, 79.5f, 16f, 97.74f, 16f, 128f)
                reflectiveCurveToRelative(3.08f, 48.5f, 5.67f, 58.48f)
                arcToRelative(24f, 24f, 0f, false, false, 14.49f, 16.41f)
                curveTo(69f, 215.56f, 120.4f, 216f, 127.34f, 216f)
                horizontalLineToRelative(1.32f)
                curveToRelative(6.94f, 0f, 58.37f, -0.44f, 91.18f, -13.11f)
                arcToRelative(24f, 24f, 0f, false, false, 14.49f, -16.41f)
                curveToRelative(2.59f, -10f, 5.67f, -28.22f, 5.67f, -58.48f)
                reflectiveCurveTo(236.92f, 79.5f, 234.33f, 69.52f)
                close()
                moveToRelative(-15.49f, 113f)
                arcToRelative(8f, 8f, 0f, false, true, -4.77f, 5.49f)
                curveToRelative(-31.65f, 12.22f, -85.48f, 12f, -86.12f, 12f)
                reflectiveCurveToRelative(-54.37f, 0.18f, -86f, -12f)
                arcToRelative(8f, 8f, 0f, false, true, -4.77f, -5.49f)
                curveTo(34.8f, 173.39f, 32f, 156.57f, 32f, 128f)
                reflectiveCurveToRelative(2.8f, -45.39f, 5.16f, -54.47f)
                arcTo(8f, 8f, 0f, false, true, 41.93f, 68f)
                curveTo(73.58f, 55.82f, 127.4f, 56f, 128.05f, 56f)
                reflectiveCurveToRelative(54.37f, -0.18f, 86f, 12f)
                arcToRelative(8f, 8f, 0f, false, true, 4.77f, 5.49f)
                curveTo(221.2f, 82.61f, 224f, 99.43f, 224f, 128f)
                reflectiveCurveTo(221.2f, 173.39f, 218.84f, 182.47f)
                close()
            }
        }.build()
        return _YoutubeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeLogo: ImageVector? = null
