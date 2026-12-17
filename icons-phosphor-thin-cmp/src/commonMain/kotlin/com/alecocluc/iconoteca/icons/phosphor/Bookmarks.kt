package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bookmarks: ImageVector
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
            ) {
                moveTo(192f, 28f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 84f, 40f)
                verticalLineTo(60f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 72f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 6.33f, 3.25f)
                lineTo(112f, 188.92f)
                lineToRelative(53.69f, 38.33f)
                arcTo(3.94f, 3.94f, 0f, false, false, 168f, 228f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 1.83f, -0.44f)
                arcTo(4f, 4f, 0f, false, false, 172f, 224f)
                verticalLineTo(176.92f)
                lineToRelative(25.68f, 18.33f)
                arcTo(3.94f, 3.94f, 0f, false, false, 200f, 196f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 1.83f, -0.44f)
                arcTo(4f, 4f, 0f, false, false, 204f, 192f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 192f, 28f)
                close()
                moveTo(164f, 216.23f)
                lineToRelative(-49.68f, -35.48f)
                arcToRelative(4f, 4f, 0f, false, false, -4.65f, 0f)
                lineTo(60f, 216.23f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(32f, -32f)
                lineToRelative(-24f, -17.14f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(92f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null
