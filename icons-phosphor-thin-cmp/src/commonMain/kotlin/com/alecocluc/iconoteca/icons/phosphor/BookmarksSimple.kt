package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BookmarksSimple: ImageVector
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
                moveTo(160f, 60f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 72f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 6.33f, 3.25f)
                lineTo(112f, 188.92f)
                lineToRelative(53.69f, 38.33f)
                arcTo(3.94f, 3.94f, 0f, false, false, 168f, 228f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 1.83f, -0.44f)
                arcTo(4f, 4f, 0f, false, false, 172f, 224f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 160f, 60f)
                close()
                moveToRelative(4f, 156.23f)
                lineToRelative(-49.68f, -35.49f)
                arcToRelative(4f, 4f, 0f, false, false, -4.65f, 0f)
                lineTo(60f, 216.23f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(204f, 40f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(192f)
                arcTo(12f, 12f, 0f, false, true, 204f, 40f)
                close()
            }
        }.build()
        return _BookmarksSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarksSimple: ImageVector? = null
