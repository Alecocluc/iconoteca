package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkMultiple32: ImageVector
    get() {
        if (_BookmarkMultiple32 != null) {
            return _BookmarkMultiple32!!
        }
        _BookmarkMultiple32 = ImageVector.Builder(
            name = "BookmarkMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 4f)
                horizontalLineToRelative(10.2f)
                arcTo(5.5f, 5.5f, 0f, false, true, 25f, 9.5f)
                verticalLineToRelative(16.66f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 2f, -3.23f)
                verticalLineTo(9.5f)
                arcTo(7.5f, 7.5f, 0f, false, false, 19.5f, 2f)
                horizontalLineToRelative(-6.97f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -3.22f, 2f)
                close()
                moveToRelative(-0.55f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 9.75f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.6f, 0.8f)
                lineToRelative(6.94f, -5.09f)
                lineToRelative(7.92f, 5.13f)
                arcTo(1f, 1f, 0f, false, false, 23f, 29f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 6f)
                horizontalLineTo(8.75f)
                close()
            }
        }.build()
        return _BookmarkMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple32: ImageVector? = null
