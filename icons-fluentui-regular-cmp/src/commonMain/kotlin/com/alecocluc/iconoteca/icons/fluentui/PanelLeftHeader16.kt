package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeader16: ImageVector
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
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 6.5f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                close()
                moveTo(6f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(1f, 3.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _PanelLeftHeader16!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader16: ImageVector? = null
