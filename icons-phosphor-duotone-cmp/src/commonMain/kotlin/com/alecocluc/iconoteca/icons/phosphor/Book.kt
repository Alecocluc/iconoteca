package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Book: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 32f)
                verticalLineTo(192f)
                horizontalLineTo(72f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineTo(56f)
                arcTo(24f, 24f, 0f, false, true, 72f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 24f)
                horizontalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 40f, 56f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 208f, 24f)
                close()
                moveToRelative(-8f, 160f)
                horizontalLineTo(72f)
                arcToRelative(31.82f, 31.82f, 0f, false, false, -16f, 4.29f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 72f, 40f)
                horizontalLineTo(200f)
                close()
            }
        }.build()
        return _Book!!
    }

@Suppress("ObjectPropertyName")
private var _Book: ImageVector? = null
