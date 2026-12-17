package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PanelLeftFocusRight32: ImageVector
    get() {
        if (_PanelLeftFocusRight32 != null) {
            return _PanelLeftFocusRight32!!
        }
        _PanelLeftFocusRight32 = ImageVector.Builder(
            name = "PanelLeftFocusRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(6.5f, 5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineTo(11f)
                verticalLineTo(5f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _PanelLeftFocusRight32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftFocusRight32: ImageVector? = null
