package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatsCircle: ImageVector
    get() {
        if (_ChatsCircle != null) {
            return _ChatsCircle!!
        }
        _ChatsCircle = ImageVector.Builder(
            name = "ChatsCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 187.13f)
                arcToRelative(78f, 78f, 0f, false, false, -61.5f, -112.71f)
                arcTo(78f, 78f, 0f, true, false, 26.34f, 139.13f)
                lineTo(18.47f, 166.7f)
                arcTo(12f, 12f, 0f, false, false, 33.3f, 181.53f)
                lineToRelative(27.57f, -7.87f)
                arcToRelative(78.25f, 78.25f, 0f, false, false, 26.94f, 7.9f)
                arcToRelative(78.05f, 78.05f, 0f, false, false, 107.32f, 40.1f)
                lineToRelative(27.57f, 7.87f)
                arcToRelative(12f, 12f, 0f, false, false, 14.83f, -14.83f)
                close()
                moveTo(61.53f, 161.23f)
                arcToRelative(5.82f, 5.82f, 0f, false, false, -1.65f, 0.23f)
                lineTo(30f, 170f)
                lineToRelative(8.53f, -29.87f)
                arcToRelative(6f, 6f, 0f, false, false, -0.5f, -4.53f)
                arcTo(66f, 66f, 0f, true, true, 64.41f, 162f)
                arcTo(6.1f, 6.1f, 0f, false, false, 61.53f, 161.23f)
                close()
                moveToRelative(155.93f, 26.89f)
                lineTo(226f, 218f)
                lineToRelative(-29.87f, -8.53f)
                arcToRelative(6f, 6f, 0f, false, false, -4.53f, 0.5f)
                arcToRelative(66f, 66f, 0f, false, true, -90.48f, -28.15f)
                arcToRelative(77.92f, 77.92f, 0f, false, false, 71f, -94.68f)
                arcTo(66f, 66f, 0f, false, true, 218f, 183.59f)
                arcTo(6f, 6f, 0f, false, false, 217.46f, 188.12f)
                close()
            }
        }.build()
        return _ChatsCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsCircle: ImageVector? = null
