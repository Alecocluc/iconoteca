package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Volleyball: ImageVector
    get() {
        if (_Volleyball != null) {
            return _Volleyball!!
        }
        _Volleyball = ImageVector.Builder(
            name = "Volleyball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveTo(96.83f, 50f)
                arcToRelative(83.49f, 83.49f, 0f, false, true, 17.92f, -5f)
                arcTo(84f, 84f, 0f, false, true, 161.26f, 116f)
                horizontalLineTo(134.93f)
                close()
                moveToRelative(38.1f, 90f)
                horizontalLineToRelative(76.2f)
                arcToRelative(83.37f, 83.37f, 0f, false, true, -4.69f, 18f)
                arcToRelative(84.07f, 84.07f, 0f, false, true, -84.68f, 4.79f)
                close()
                moveToRelative(76.2f, -24f)
                horizontalLineTo(185.29f)
                arcToRelative(107.43f, 107.43f, 0f, false, false, -14.4f, -49.71f)
                arcTo(108.71f, 108.71f, 0f, false, false, 159.5f, 50.15f)
                arcTo(84.21f, 84.21f, 0f, false, true, 211.13f, 116f)
                close()
                moveTo(76.07f, 62.05f)
                lineTo(89f, 84.39f)
                arcToRelative(107.44f, 107.44f, 0f, false, false, -35.85f, 37.32f)
                arcToRelative(108.9f, 108.9f, 0f, false, false, -8.28f, 18f)
                arcTo(83.65f, 83.65f, 0f, false, true, 76.07f, 62.05f)
                close()
                moveTo(62.79f, 180.87f)
                arcTo(84f, 84f, 0f, false, true, 101f, 105.2f)
                lineTo(114.14f, 128f)
                lineTo(76.07f, 194f)
                arcTo(84.68f, 84.68f, 0f, false, true, 62.79f, 180.87f)
                close()
                moveToRelative(34f, 25.11f)
                lineToRelative(12.92f, -22.37f)
                arcTo(107.41f, 107.41f, 0f, false, false, 160f, 196f)
                arcToRelative(109f, 109f, 0f, false, false, 19.59f, -1.78f)
                arcTo(83.72f, 83.72f, 0f, false, true, 96.83f, 206f)
                close()
            }
        }.build()
        return _Volleyball!!
    }

@Suppress("ObjectPropertyName")
private var _Volleyball: ImageVector? = null
