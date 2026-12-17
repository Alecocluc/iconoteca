package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeader16: ImageVector
    get() {
        if (_PanelLeftHeader16 != null) {
            return _PanelLeftHeader16!!
        }
        _PanelLeftHeader16 = ImageVector.Builder(
            name = "PanelLeftHeader16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(11f, 1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, 1f)
                verticalLineTo(12f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _PanelLeftHeader16!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader16: ImageVector? = null
