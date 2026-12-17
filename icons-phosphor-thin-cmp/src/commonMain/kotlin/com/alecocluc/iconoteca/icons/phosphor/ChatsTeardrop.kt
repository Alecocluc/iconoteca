package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatsTeardrop: ImageVector
    get() {
        if (_ChatsTeardrop != null) {
            return _ChatsTeardrop!!
        }
        _ChatsTeardrop = ImageVector.Builder(
            name = "ChatsTeardrop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166.76f, 76.32f)
                arcTo(76f, 76f, 0f, false, false, 20f, 104f)
                verticalLineToRelative(66f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                horizontalLineTo(89.33f)
                arcTo(76.13f, 76.13f, 0f, false, false, 160f, 228f)
                horizontalLineToRelative(66f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                verticalLineTo(152f)
                arcTo(76f, 76f, 0f, false, false, 166.76f, 76.32f)
                close()
                moveTo(28f, 170f)
                verticalLineTo(104f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, 68f)
                horizontalLineTo(30f)
                arcTo(2f, 2f, 0f, false, true, 28f, 170f)
                close()
                moveToRelative(200f, 48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(160f)
                arcTo(68.16f, 68.16f, 0f, false, true, 98f, 180f)
                arcTo(76f, 76f, 0f, false, false, 169.5f, 84.67f)
                arcTo(68f, 68f, 0f, false, true, 228f, 152f)
                close()
            }
        }.build()
        return _ChatsTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsTeardrop: ImageVector? = null
