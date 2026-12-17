package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftFocusRight28: ImageVector
    get() {
        if (_PanelLeftFocusRight28 != null) {
            return _PanelLeftFocusRight28!!
        }
        _PanelLeftFocusRight28 = ImageVector.Builder(
            name = "PanelLeftFocusRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 20.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                close()
                moveToRelative(3.75f, 2.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(9f)
                verticalLineToRelative(17f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _PanelLeftFocusRight28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftFocusRight28: ImageVector? = null
