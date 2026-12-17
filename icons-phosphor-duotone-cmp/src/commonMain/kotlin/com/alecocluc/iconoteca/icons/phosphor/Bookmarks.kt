package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bookmarks: ImageVector
    get() {
        if (_Bookmarks != null) {
            return _Bookmarks!!
        }
        _Bookmarks = ImageVector.Builder(
            name = "Bookmarks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 40f)
                verticalLineTo(192f)
                lineToRelative(-32f, -22.85f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 200f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                horizontalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 80f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 72f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 12.65f, 6.51f)
                lineTo(112f, 193.83f)
                lineToRelative(51.36f, 36.68f)
                arcTo(8f, 8f, 0f, false, false, 176f, 224f)
                verticalLineTo(184.69f)
                lineToRelative(19.35f, 13.82f)
                arcTo(8f, 8f, 0f, false, false, 208f, 192f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 192f, 24f)
                close()
                moveTo(160f, 208.46f)
                lineToRelative(-43.36f, -31f)
                arcToRelative(8f, 8f, 0f, false, false, -9.3f, 0f)
                lineTo(64f, 208.45f)
                verticalLineTo(72f)
                horizontalLineToRelative(96f)
                close()
                moveToRelative(32f, -32f)
                lineTo(176f, 165f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(96f)
                verticalLineTo(40f)
                horizontalLineToRelative(96f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null
