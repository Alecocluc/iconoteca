package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Book: ImageVector
    get() {
        if (_Book != null) {
            return _Book!!
        }
        _Book = ImageVector.Builder(
            name = "Book",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 26f)
                horizontalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 42f, 56f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(54f)
                verticalLineToRelative(-2f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 208f, 26f)
                close()
                moveToRelative(-6f, 160f)
                horizontalLineTo(72f)
                arcToRelative(29.87f, 29.87f, 0f, false, false, -18f, 6f)
                verticalLineTo(56f)
                arcTo(18f, 18f, 0f, false, true, 72f, 38f)
                horizontalLineTo(202f)
                close()
            }
        }.build()
        return _Book!!
    }

@Suppress("ObjectPropertyName")
private var _Book: ImageVector? = null
