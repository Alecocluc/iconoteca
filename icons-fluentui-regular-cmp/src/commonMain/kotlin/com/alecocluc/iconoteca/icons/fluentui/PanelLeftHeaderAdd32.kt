package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeaderAdd32: ImageVector
    get() {
        if (_PanelLeftHeaderAdd32 != null) {
            return _PanelLeftHeaderAdd32!!
        }
        _PanelLeftHeaderAdd32 = ImageVector.Builder(
            name = "PanelLeftHeaderAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(2.51f)
                curveToRelative(0.25f, 0.71f, 0.6f, 1.38f, 1f, 2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(8.84f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -2f, -1.82f)
                verticalLineTo(13f)
                horizontalLineTo(12f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(16f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-2f, -5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineTo(10f)
                verticalLineTo(6f)
                close()
                moveToRelative(20.5f, 17f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(24f, 18.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(22f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-3.75f)
                close()
            }
        }.build()
        return _PanelLeftHeaderAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeaderAdd32: ImageVector? = null
