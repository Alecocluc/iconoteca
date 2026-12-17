package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFour16: ImageVector
    get() {
        if (_LayoutColumnFour16 != null) {
            return _LayoutColumnFour16!!
        }
        _LayoutColumnFour16 = ImageVector.Builder(
            name = "LayoutColumnFour16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14f)
                horizontalLineTo(11f)
                verticalLineTo(2f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-1f, -12f)
                horizontalLineTo(5f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(2f)
                close()
                moveToRelative(6.5f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(7f)
                close()
                moveTo(4f, 2.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, 2.45f)
                verticalLineTo(2.05f)
                close()
            }
        }.build()
        return _LayoutColumnFour16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFour16: ImageVector? = null
