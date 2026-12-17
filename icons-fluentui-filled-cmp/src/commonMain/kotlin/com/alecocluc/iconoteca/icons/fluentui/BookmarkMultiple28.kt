package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkMultiple28: ImageVector
    get() {
        if (_BookmarkMultiple28 != null) {
            return _BookmarkMultiple28!!
        }
        _BookmarkMultiple28 = ImageVector.Builder(
            name = "BookmarkMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 3.5f)
                arcTo(3f, 3f, 0f, false, true, 11f, 2f)
                horizontalLineToRelative(6.75f)
                curveTo(20.65f, 2f, 23f, 4.35f, 23f, 7.25f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, -1.5f, 2.6f)
                verticalLineTo(7.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(8.4f)
                close()
                moveTo(5f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(17.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, 0.62f)
                lineToRelative(-6.33f, -4.22f)
                lineToRelative(-6.33f, 4.22f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 25.25f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _BookmarkMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple28: ImageVector? = null
