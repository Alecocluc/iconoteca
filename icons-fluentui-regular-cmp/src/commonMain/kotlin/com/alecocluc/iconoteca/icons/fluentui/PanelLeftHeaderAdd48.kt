package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeaderAdd48: ImageVector
    get() {
        if (_PanelLeftHeaderAdd48 != null) {
            return _PanelLeftHeaderAdd48!!
        }
        _PanelLeftHeaderAdd48 = ImageVector.Builder(
            name = "PanelLeftHeaderAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13.25f)
                curveTo(4f, 9.8f, 6.8f, 7f, 10.25f, 7f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 7f, 44f, 9.8f, 44f, 13.25f)
                verticalLineToRelative(12.37f)
                curveToRelative(-0.75f, -0.72f, -1.6f, -1.36f, -2.5f, -1.88f)
                verticalLineTo(20.5f)
                horizontalLineTo(18.25f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(4.23f)
                curveToRelative(0.24f, 0.87f, 0.57f, 1.71f, 0.98f, 2.5f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineToRelative(-21.5f)
                close()
                moveTo(18.25f, 18f)
                horizontalLineTo(41.5f)
                verticalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-19.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(-8f, -8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-29f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(35f, 46f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(0f, -19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _PanelLeftHeaderAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeaderAdd48: ImageVector? = null
