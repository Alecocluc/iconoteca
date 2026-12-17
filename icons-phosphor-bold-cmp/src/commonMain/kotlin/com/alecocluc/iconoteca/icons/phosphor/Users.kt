package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Users: ImageVector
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
            ) {
                moveTo(125.18f, 156.94f)
                arcToRelative(64f, 64f, 0f, true, false, -82.36f, 0f)
                arcToRelative(100.23f, 100.23f, 0f, false, false, -39.49f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 19.35f, 14.2f)
                arcToRelative(76f, 76f, 0f, false, true, 122.64f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 19.36f, -14.2f)
                arcTo(100.33f, 100.33f, 0f, false, false, 125.18f, 156.94f)
                close()
                moveTo(44f, 108f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, 40f)
                arcTo(40f, 40f, 0f, false, true, 44f, 108f)
                close()
                moveToRelative(206.1f, 97.67f)
                arcToRelative(12f, 12f, 0f, false, true, -16.78f, -2.57f)
                arcTo(76.31f, 76.31f, 0f, false, false, 172f, 172f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(40f, 40f, 0f, true, false, -14.85f, -77.16f)
                arcToRelative(12f, 12f, 0f, true, true, -8.92f, -22.28f)
                arcToRelative(64f, 64f, 0f, false, true, 65f, 108.38f)
                arcToRelative(100.23f, 100.23f, 0f, false, true, 39.49f, 32f)
                arcTo(12f, 12f, 0f, false, true, 250.1f, 205.67f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
