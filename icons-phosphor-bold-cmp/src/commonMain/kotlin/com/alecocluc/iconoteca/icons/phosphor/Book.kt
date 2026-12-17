package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Book: ImageVector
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
                moveTo(208f, 20f)
                horizontalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 36f, 56f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(60f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 208f, 20f)
                close()
                moveTo(196f, 172f)
                horizontalLineTo(72f)
                arcToRelative(35.59f, 35.59f, 0f, false, false, -12f, 2.06f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 72f, 44f)
                horizontalLineTo(196f)
                close()
            }
        }.build()
        return _Book!!
    }

@Suppress("ObjectPropertyName")
private var _Book: ImageVector? = null
