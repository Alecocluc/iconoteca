package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BookmarksSimple: ImageVector
    get() {
        if (_BookmarksSimple != null) {
            return _BookmarksSimple!!
        }
        _BookmarksSimple = ImageVector.Builder(
            name = "BookmarksSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 56f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 72f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 12.65f, 6.51f)
                lineTo(112f, 193.83f)
                lineToRelative(51.36f, 36.68f)
                arcTo(8f, 8f, 0f, false, false, 176f, 224f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 160f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(192f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 192f, 24f)
                close()
            }
        }.build()
        return _BookmarksSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarksSimple: ImageVector? = null
