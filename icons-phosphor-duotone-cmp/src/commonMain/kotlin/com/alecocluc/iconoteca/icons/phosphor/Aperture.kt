package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Aperture: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(195.88f, 60.12f)
                arcToRelative(96f, 96f, 0f, true, false, 0f, 135.76f)
                arcTo(96f, 96f, 0f, false, false, 195.88f, 60.12f)
                close()
                moveToRelative(-55.34f, 103f)
                horizontalLineToRelative(0f)
                lineToRelative(-36.68f, -6.69f)
                horizontalLineToRelative(0f)
                lineTo(91.32f, 121.3f)
                lineToRelative(24.14f, -28.41f)
                horizontalLineToRelative(0f)
                lineToRelative(36.68f, 6.69f)
                lineToRelative(12.54f, 35.12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.54f, 54.46f)
                arcTo(104f, 104f, 0f, false, false, 54.46f, 201.54f)
                arcTo(104f, 104f, 0f, false, false, 201.54f, 54.46f)
                close()
                moveTo(190.23f, 65.78f)
                arcToRelative(88.18f, 88.18f, 0f, false, true, 11f, 13.48f)
                lineTo(167.55f, 119f)
                lineTo(139.63f, 40.78f)
                arcTo(87.34f, 87.34f, 0f, false, true, 190.23f, 65.78f)
                close()
                moveTo(155.59f, 133f)
                lineToRelative(-18.16f, 21.37f)
                lineToRelative(-27.59f, -5f)
                lineTo(100.41f, 123f)
                lineToRelative(18.16f, -21.37f)
                lineToRelative(27.59f, 5f)
                close()
                moveTo(65.77f, 65.78f)
                arcToRelative(87.34f, 87.34f, 0f, false, true, 56.66f, -25.59f)
                lineToRelative(17.51f, 49f)
                lineTo(58.3f, 74.32f)
                arcTo(88f, 88f, 0f, false, true, 65.77f, 65.78f)
                close()
                moveTo(46.65f, 161.54f)
                arcToRelative(88.41f, 88.41f, 0f, false, true, 2.53f, -72.62f)
                lineToRelative(51.21f, 9.35f)
                close()
                moveToRelative(19.12f, 28.68f)
                arcToRelative(88.18f, 88.18f, 0f, false, true, -11f, -13.48f)
                lineTo(88.45f, 137f)
                lineToRelative(27.92f, 78.18f)
                arcTo(87.34f, 87.34f, 0f, false, true, 65.77f, 190.22f)
                close()
                moveToRelative(124.46f, 0f)
                arcToRelative(87.34f, 87.34f, 0f, false, true, -56.66f, 25.59f)
                lineToRelative(-17.51f, -49f)
                lineToRelative(81.64f, 14.91f)
                arcTo(88f, 88f, 0f, false, true, 190.23f, 190.22f)
                close()
                moveToRelative(-34.62f, -32.49f)
                lineToRelative(53.74f, -63.27f)
                arcToRelative(88.41f, 88.41f, 0f, false, true, -2.53f, 72.62f)
                close()
            }
        }.build()
        return _Aperture!!
    }

@Suppress("ObjectPropertyName")
private var _Aperture: ImageVector? = null
