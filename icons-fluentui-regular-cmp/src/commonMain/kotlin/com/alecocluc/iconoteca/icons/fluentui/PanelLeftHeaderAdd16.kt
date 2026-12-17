package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeaderAdd16: ImageVector
    get() {
        if (_PanelLeftHeaderAdd16 != null) {
            return _PanelLeftHeaderAdd16!!
        }
        _PanelLeftHeaderAdd16 = ImageVector.Builder(
            name = "PanelLeftHeaderAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(6f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                close()
                moveToRelative(11f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(3.5f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(8f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                close()
                moveTo(7f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _PanelLeftHeaderAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeaderAdd16: ImageVector? = null
