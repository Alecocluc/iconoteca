package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.YoutubeLogo: ImageVector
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
                moveTo(163.33f, 123f)
                lineToRelative(-48f, -32f)
                arcTo(6f, 6f, 0f, false, false, 106f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, 5f)
                lineToRelative(48f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10f)
                close()
                moveTo(118f, 148.79f)
                verticalLineTo(107.21f)
                lineTo(149.18f, 128f)
                close()
                moveTo(232.4f, 70f)
                arcToRelative(22f, 22f, 0f, false, false, -13.28f, -15f)
                curveTo(185f, 41.79f, 130.27f, 42f, 128f, 42f)
                reflectiveCurveToRelative(-57f, -0.21f, -91.16f, 13f)
                arcTo(22f, 22f, 0f, false, false, 23.6f, 70f)
                curveTo(21.05f, 79.89f, 18f, 98f, 18f, 128f)
                reflectiveCurveToRelative(3.05f, 48.11f, 5.6f, 58f)
                arcToRelative(22f, 22f, 0f, false, false, 13.28f, 15f)
                curveTo(71f, 214.21f, 125.72f, 214f, 128f, 214f)
                horizontalLineToRelative(0.71f)
                curveToRelative(6.91f, 0f, 58f, -0.44f, 90.45f, -13f)
                arcToRelative(22f, 22f, 0f, false, false, 13.28f, -15f)
                curveToRelative(2.55f, -9.87f, 5.6f, -27.93f, 5.6f, -58f)
                reflectiveCurveTo(235f, 79.89f, 232.4f, 70f)
                close()
                moveTo(220.78f, 183f)
                arcToRelative(10f, 10f, 0f, false, true, -6f, 6.86f)
                curveTo(182.78f, 202.19f, 128.58f, 202f, 128f, 202f)
                reflectiveCurveToRelative(-54.71f, 0.2f, -86.75f, -12.17f)
                arcToRelative(10f, 10f, 0f, false, true, -6f, -6.86f)
                curveTo(32.84f, 173.78f, 30f, 156.78f, 30f, 128f)
                reflectiveCurveToRelative(2.84f, -45.78f, 5.22f, -55f)
                arcToRelative(10f, 10f, 0f, false, true, 6f, -6.86f)
                curveTo(72.06f, 54.26f, 123.53f, 54f, 127.76f, 54f)
                horizontalLineTo(128f)
                curveToRelative(0.54f, 0f, 54.71f, -0.2f, 86.75f, 12.17f)
                arcToRelative(10f, 10f, 0f, false, true, 6f, 6.86f)
                curveToRelative(2.38f, 9.19f, 5.22f, 26.19f, 5.22f, 55f)
                reflectiveCurveTo(223.16f, 173.78f, 220.78f, 183f)
                close()
            }
        }.build()
        return _YoutubeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeLogo: ImageVector? = null
