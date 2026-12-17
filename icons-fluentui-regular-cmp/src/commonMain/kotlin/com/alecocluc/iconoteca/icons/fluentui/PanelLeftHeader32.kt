package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeader32: ImageVector
    get() {
        if (_PanelLeftHeader32 != null) {
            return _PanelLeftHeader32!!
        }
        _PanelLeftHeader32 = ImageVector.Builder(
            name = "PanelLeftHeader32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
                moveToRelative(5.5f, 9f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(12f)
                verticalLineTo(13f)
                close()
                moveToRelative(16f, -2f)
                horizontalLineTo(12f)
                verticalLineTo(6f)
                horizontalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineTo(11f)
                close()
                moveTo(6.5f, 6f)
                horizontalLineTo(10f)
                verticalLineToRelative(20f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                close()
            }
        }.build()
        return _PanelLeftHeader32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader32: ImageVector? = null
