package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkMultiple48: ImageVector
    get() {
        if (_BookmarkMultiple48 != null) {
            return _BookmarkMultiple48!!
        }
        _BookmarkMultiple48 = ImageVector.Builder(
            name = "BookmarkMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.67f, 6.5f)
                horizontalLineToRelative(14.08f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 7.75f, 7.75f)
                verticalLineToRelative(24.08f)
                arcTo(5f, 5f, 0f, false, false, 39f, 34f)
                verticalLineTo(14.25f)
                curveTo(39f, 8.59f, 34.4f, 4f, 28.75f, 4f)
                horizontalLineTo(19f)
                arcToRelative(5f, 5f, 0f, false, false, -4.33f, 2.5f)
                close()
                moveTo(14f, 9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(28.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.94f, 1.04f)
                lineToRelative(10.56f, -7.04f)
                lineToRelative(10.56f, 7.04f)
                arcTo(1.25f, 1.25f, 0f, false, false, 34f, 42.75f)
                verticalLineTo(14f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _BookmarkMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple48: ImageVector? = null
