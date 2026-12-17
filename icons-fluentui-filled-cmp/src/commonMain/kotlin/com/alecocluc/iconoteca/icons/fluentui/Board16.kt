package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board16: ImageVector
    get() {
        if (_Board16 != null) {
            return _Board16!!
        }
        _Board16 = ImageVector.Builder(
            name = "Board16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(14f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(5.5f, 9f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(-6.5f, 3f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Board16!!
    }

@Suppress("ObjectPropertyName")
private var _Board16: ImageVector? = null
