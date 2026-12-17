package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudLightning: ImageVector
    get() {
        if (_CloudLightning != null) {
            return _CloudLightning!!
        }
        _CloudLightning = ImageVector.Builder(
            name = "CloudLightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 18f)
                arcTo(74.21f, 74.21f, 0f, false, false, 86.11f, 67.3f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, -1.83f, -0.62f)
                arcTo(50.83f, 50.83f, 0f, false, false, 76f, 66f)
                arcToRelative(50f, 50f, 0f, false, false, 0f, 100f)
                horizontalLineToRelative(41.4f)
                lineTo(98.85f, 196.91f)
                arcTo(6f, 6f, 0f, false, false, 104f, 206f)
                horizontalLineToRelative(29.4f)
                lineToRelative(-18.55f, 30.91f)
                arcToRelative(6f, 6f, 0f, false, false, 10.3f, 6.18f)
                lineToRelative(24f, -40f)
                arcTo(6f, 6f, 0f, false, false, 144f, 194f)
                horizontalLineTo(114.6f)
                lineToRelative(16.8f, -28f)
                horizontalLineTo(156f)
                arcToRelative(74f, 74f, 0f, false, false, 0f, -148f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(76f)
                arcToRelative(38f, 38f, 0f, true, true, 6.31f, -75.48f)
                arcToRelative(6.82f, 6.82f, 0f, false, false, 0.79f, 0.08f)
                arcTo(72.86f, 72.86f, 0f, false, false, 82f, 87.65f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0.7f)
                arcTo(62.06f, 62.06f, 0f, true, true, 156f, 154f)
                close()
            }
        }.build()
        return _CloudLightning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLightning: ImageVector? = null
