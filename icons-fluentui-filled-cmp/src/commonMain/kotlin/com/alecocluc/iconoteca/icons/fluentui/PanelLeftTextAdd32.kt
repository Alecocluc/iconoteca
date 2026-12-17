package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftTextAdd32: ImageVector
    get() {
        if (_PanelLeftTextAdd32 != null) {
            return _PanelLeftTextAdd32!!
        }
        _PanelLeftTextAdd32 = ImageVector.Builder(
            name = "PanelLeftTextAdd32",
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
                verticalLineToRelative(8.84f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -2f, -1.82f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(1.51f)
                curveToRelative(0.25f, 0.71f, 0.6f, 1.38f, 1f, 2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(4.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _PanelLeftTextAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftTextAdd32: ImageVector? = null
