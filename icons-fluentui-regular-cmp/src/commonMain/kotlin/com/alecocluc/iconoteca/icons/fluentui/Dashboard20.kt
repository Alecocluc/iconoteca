package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dashboard20: ImageVector
    get() {
        if (_Dashboard20 != null) {
            return _Dashboard20!!
        }
        _Dashboard20 = ImageVector.Builder(
            name = "Dashboard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(4f, 14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(4f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(8f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7f, 8f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Dashboard20!!
    }

@Suppress("ObjectPropertyName")
private var _Dashboard20: ImageVector? = null
