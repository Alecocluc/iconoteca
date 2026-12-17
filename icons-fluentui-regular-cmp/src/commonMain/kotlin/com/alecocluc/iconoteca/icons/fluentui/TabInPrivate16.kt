package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabInPrivate16: ImageVector
    get() {
        if (_TabInPrivate16 != null) {
            return _TabInPrivate16!!
        }
        _TabInPrivate16 = ImageVector.Builder(
            name = "TabInPrivate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.3f)
                lineTo(3f, 6.3f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 3.7f)
                lineTo(7.7f, 3f)
                horizontalLineToRelative(2.6f)
                lineTo(3f, 10.3f)
                verticalLineTo(7.7f)
                close()
                moveTo(11.7f, 3f)
                horizontalLineToRelative(0.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.3f)
                lineTo(4.3f, 13f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-0.3f)
                lineTo(11.7f, 3f)
                close()
                moveTo(13f, 5.7f)
                verticalLineToRelative(2.6f)
                lineTo(8.3f, 13f)
                horizontalLineTo(5.7f)
                lineTo(13f, 5.7f)
                close()
                moveToRelative(0f, 4f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.7f)
                lineTo(13f, 9.7f)
                close()
            }
        }.build()
        return _TabInPrivate16!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate16: ImageVector? = null
