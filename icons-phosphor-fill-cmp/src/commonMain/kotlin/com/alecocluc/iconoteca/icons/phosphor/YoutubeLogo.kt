package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.YoutubeLogo: ImageVector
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
                moveToRelative(-72.11f, 61.81f)
                lineToRelative(-48f, 32f)
                arcTo(4f, 4f, 0f, false, true, 108f, 160f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 6.22f, -3.33f)
                lineToRelative(48f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 6.66f)
                close()
            }
        }.build()
        return _YoutubeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeLogo: ImageVector? = null
