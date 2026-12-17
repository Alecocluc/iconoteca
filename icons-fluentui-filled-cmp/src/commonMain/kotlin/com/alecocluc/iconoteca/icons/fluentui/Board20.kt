package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board20: ImageVector
    get() {
        if (_Board20 != null) {
            return _Board20!!
        }
        _Board20 = ImageVector.Builder(
            name = "Board20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(9f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(17f, 13f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-7.5f, 4f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _Board20!!
    }

@Suppress("ObjectPropertyName")
private var _Board20: ImageVector? = null
