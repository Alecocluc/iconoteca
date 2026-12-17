package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeader32: ImageVector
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
                moveTo(30f, 23.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                close()
                moveToRelative(-2f, -15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(16f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(0f, 4.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _PanelLeftHeader32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader32: ImageVector? = null
