package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabInPrivate16: ImageVector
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
                moveToRelative(-0.5f, 2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.8f)
                lineTo(3.5f, 5.8f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 3.2f)
                lineToRelative(3.7f, -3.7f)
                horizontalLineToRelative(2.6f)
                lineTo(3.5f, 9.8f)
                verticalLineTo(7.2f)
                close()
                moveToRelative(7.7f, -3.7f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.8f)
                lineToRelative(-7.7f, 7.7f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.8f)
                lineToRelative(7.7f, -7.7f)
                close()
                moveToRelative(1.3f, 2.7f)
                verticalLineToRelative(2.6f)
                lineToRelative(-3.7f, 3.7f)
                horizontalLineTo(6.2f)
                lineToRelative(6.3f, -6.3f)
                close()
                moveToRelative(0f, 4f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(2.3f, -2.3f)
                close()
            }
        }.build()
        return _TabInPrivate16!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate16: ImageVector? = null
