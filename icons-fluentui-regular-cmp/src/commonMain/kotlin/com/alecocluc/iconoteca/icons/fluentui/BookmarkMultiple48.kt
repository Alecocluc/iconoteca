package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkMultiple48: ImageVector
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
                arcTo(5f, 5f, 0f, false, true, 19f, 4f)
                horizontalLineToRelative(9.75f)
                curveTo(34.4f, 4f, 39f, 8.59f, 39f, 14.25f)
                verticalLineTo(34f)
                arcToRelative(5f, 5f, 0f, false, true, -2.5f, 4.33f)
                verticalLineTo(14.25f)
                arcToRelative(7.75f, 7.75f, 0f, false, false, -7.75f, -7.75f)
                horizontalLineTo(14.67f)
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
                moveToRelative(-2.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(26.41f)
                lineToRelative(-9.3f, -6.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-9.3f, 6.2f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _BookmarkMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple48: ImageVector? = null
