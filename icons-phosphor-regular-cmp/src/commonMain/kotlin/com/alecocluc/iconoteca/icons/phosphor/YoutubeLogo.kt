package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.YoutubeLogo: ImageVector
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
                curveToRelative(-31.65f, 12.22f, -85.48f, 12f, -86f, 12f)
                horizontalLineTo(128f)
                curveToRelative(-0.54f, 0f, -54.33f, 0.2f, -86f, -12f)
                arcToRelative(8f, 8f, 0f, false, true, -4.77f, -5.49f)
                curveTo(34.8f, 173.39f, 32f, 156.57f, 32f, 128f)
                reflectiveCurveToRelative(2.8f, -45.39f, 5.16f, -54.47f)
                arcTo(8f, 8f, 0f, false, true, 41.93f, 68f)
                curveToRelative(30.52f, -11.79f, 81.66f, -12f, 85.85f, -12f)
                horizontalLineToRelative(0.27f)
                curveToRelative(0.54f, 0f, 54.38f, -0.18f, 86f, 12f)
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
