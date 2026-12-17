package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftAdd32: ImageVector
    get() {
        if (_PanelLeftAdd32 != null) {
            return _PanelLeftAdd32!!
        }
        _PanelLeftAdd32 = ImageVector.Builder(
            name = "PanelLeftAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                horizontalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(7.02f)
                curveToRelative(0.76f, 0.5f, 1.43f, 1.12f, 2f, 1.82f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(9.02f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, -1f, -2f)
                horizontalLineTo(12f)
                verticalLineTo(6f)
                close()
                moveToRelative(-2f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineTo(10f)
                close()
                moveToRelative(13f, 24.5f)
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
        return _PanelLeftAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftAdd32: ImageVector? = null
