package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkMultiple20: ImageVector
    get() {
        if (_BookmarkMultiple20 != null) {
            return _BookmarkMultiple20!!
        }
        _BookmarkMultiple20 = ImageVector.Builder(
            name = "BookmarkMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.27f, 3f)
                arcTo(2f, 2f, 0f, false, true, 8f, 2f)
                horizontalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 16f, 5.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.42f)
                lineToRelative(-0.22f, -0.15f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineTo(6.27f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.42f)
                lineTo(9f, 15.1f)
                lineToRelative(4.22f, 2.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, -0.42f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10.57f)
                lineToRelative(-3.72f, -2.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                lineTo(5f, 16.57f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _BookmarkMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple20: ImageVector? = null
