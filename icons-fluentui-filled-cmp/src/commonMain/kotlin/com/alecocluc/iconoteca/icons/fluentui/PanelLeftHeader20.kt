package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeader20: ImageVector
    get() {
        if (_PanelLeftHeader20 != null) {
            return _PanelLeftHeader20!!
        }
        _PanelLeftHeader20 = ImageVector.Builder(
            name = "PanelLeftHeader20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(8.5f)
                verticalLineTo(4f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-2f, 9f)
                horizontalLineTo(8.5f)
                verticalLineTo(8f)
                horizontalLineTo(17f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
            }
        }.build()
        return _PanelLeftHeader20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader20: ImageVector? = null
