package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link16: ImageVector
    get() {
        if (_Link16 != null) {
            return _Link16!!
        }
        _Link16 = ImageVector.Builder(
            name = "Link16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0.2f, 7f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.99f)
                horizontalLineToRelative(0.1f)
                lineToRelative(1f, -0.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.16f, -5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(1.09f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.2f, -7f)
                horizontalLineToRelative(1.2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(0.09f)
                close()
            }
        }.build()
        return _Link16!!
    }

@Suppress("ObjectPropertyName")
private var _Link16: ImageVector? = null
