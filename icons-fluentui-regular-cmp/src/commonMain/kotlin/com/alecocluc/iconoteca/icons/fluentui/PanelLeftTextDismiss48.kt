package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftTextDismiss48: ImageVector
    get() {
        if (_PanelLeftTextDismiss48 != null) {
            return _PanelLeftTextDismiss48!!
        }
        _PanelLeftTextDismiss48 = ImageVector.Builder(
            name = "PanelLeftTextDismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 15f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(0f, 9f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(1.25f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(4f, 13.25f)
                curveTo(4f, 9.8f, 6.8f, 7f, 10.25f, 7f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 7f, 44f, 9.8f, 44f, 13.25f)
                verticalLineToRelative(12.37f)
                curveToRelative(-0.75f, -0.72f, -1.6f, -1.36f, -2.5f, -1.88f)
                verticalLineTo(13.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(19f)
                verticalLineToRelative(29f)
                horizontalLineToRelative(3.48f)
                curveToRelative(0.24f, 0.87f, 0.57f, 1.71f, 0.98f, 2.5f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineToRelative(-21.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(-29f)
                horizontalLineToRelative(-6.25f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(35f, 33.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(33.58f, 35f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(35f, 36.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(36.42f, 35f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _PanelLeftTextDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftTextDismiss48: ImageVector? = null
