package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BookmarksSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 72f)
                verticalLineTo(224f)
                lineToRelative(-56f, -40f)
                lineTo(56f, 224f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 168f, 72f)
                close()
            }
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
                moveToRelative(0f, 152.46f)
                lineToRelative(-43.36f, -31f)
                arcToRelative(8f, 8f, 0f, false, false, -9.3f, 0f)
                lineTo(64f, 208.45f)
                verticalLineTo(72f)
                horizontalLineToRelative(96f)
                close()
                moveTo(208f, 40f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(192f)
                arcTo(16f, 16f, 0f, false, true, 208f, 40f)
                close()
            }
        }.build()
        return _BookmarksSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarksSimple: ImageVector? = null
