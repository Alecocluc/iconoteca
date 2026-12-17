package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Aperture: ImageVector
    get() {
        if (_Aperture != null) {
            return _Aperture!!
        }
        _Aperture = ImageVector.Builder(
            name = "Aperture",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.41f, 51.63f)
                arcToRelative(108f, 108f, 0f, true, false, 0f, 152.74f)
                arcTo(107.38f, 107.38f, 0f, false, false, 204.41f, 51.63f)
                close()
                moveToRelative(-17f, 17f)
                arcTo(83.85f, 83.85f, 0f, false, true, 196.26f, 79f)
                lineTo(169f, 111.09f)
                lineToRelative(-23.3f, -65.21f)
                arcTo(83.52f, 83.52f, 0f, false, true, 187.43f, 68.6f)
                close()
                moveToRelative(-118.85f, 0f)
                arcToRelative(83.44f, 83.44f, 0f, false, true, 51.11f, -24.2f)
                lineToRelative(14.16f, 39.65f)
                lineTo(65.71f, 71.61f)
                curveTo(66.64f, 70.59f, 67.59f, 69.59f, 68.58f, 68.6f)
                close()
                moveTo(48f, 153.7f)
                arcToRelative(84.48f, 84.48f, 0f, false, true, 3.4f, -60.3f)
                lineTo(92.84f, 101f)
                close()
                moveToRelative(20.55f, 33.7f)
                arcTo(83.94f, 83.94f, 0f, false, true, 59.74f, 177f)
                lineTo(87f, 144.91f)
                lineToRelative(23.3f, 65.21f)
                arcTo(83.53f, 83.53f, 0f, false, true, 68.58f, 187.4f)
                close()
                moveToRelative(36.36f, -63.61f)
                lineToRelative(15.18f, -17.85f)
                lineToRelative(23.06f, 4.21f)
                lineToRelative(7.88f, 22.06f)
                lineToRelative(-15.17f, 17.85f)
                lineToRelative(-23.06f, -4.21f)
                close()
                moveToRelative(82.49f, 63.61f)
                arcToRelative(83.49f, 83.49f, 0f, false, true, -51.11f, 24.2f)
                lineTo(122.15f, 172f)
                lineToRelative(68.14f, 12.44f)
                curveTo(189.36f, 185.41f, 188.41f, 186.41f, 187.43f, 187.4f)
                close()
                moveTo(163.16f, 155f)
                lineTo(208f, 102.3f)
                arcToRelative(84.43f, 84.43f, 0f, false, true, -3.41f, 60.3f)
                close()
            }
        }.build()
        return _Aperture!!
    }

@Suppress("ObjectPropertyName")
private var _Aperture: ImageVector? = null
