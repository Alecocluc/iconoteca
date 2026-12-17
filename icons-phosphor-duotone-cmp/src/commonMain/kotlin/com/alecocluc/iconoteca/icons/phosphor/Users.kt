package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Users: ImageVector
    get() {
        if (_Users != null) {
            return _Users!!
        }
        _Users = ImageVector.Builder(
            name = "Users",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 108f)
                arcTo(52f, 52f, 0f, true, true, 84f, 56f)
                arcTo(52f, 52f, 0f, false, true, 136f, 108f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117.25f, 157.92f)
                arcToRelative(60f, 60f, 0f, true, false, -66.5f, 0f)
                arcTo(95.83f, 95.83f, 0f, false, false, 3.53f, 195.63f)
                arcToRelative(8f, 8f, 0f, true, false, 13.4f, 8.74f)
                arcToRelative(80f, 80f, 0f, false, true, 134.14f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 13.4f, -8.74f)
                arcTo(95.83f, 95.83f, 0f, false, false, 117.25f, 157.92f)
                close()
                moveTo(40f, 108f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 40f, 108f)
                close()
                moveToRelative(210.14f, 98.7f)
                arcToRelative(8f, 8f, 0f, false, true, -11.07f, -2.33f)
                arcTo(79.83f, 79.83f, 0f, false, false, 172f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(44f, 44f, 0f, true, false, -16.34f, -84.87f)
                arcToRelative(8f, 8f, 0f, true, true, -5.94f, -14.85f)
                arcToRelative(60f, 60f, 0f, false, true, 55.53f, 105.64f)
                arcToRelative(95.83f, 95.83f, 0f, false, true, 47.22f, 37.71f)
                arcTo(8f, 8f, 0f, false, true, 250.14f, 206.7f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
