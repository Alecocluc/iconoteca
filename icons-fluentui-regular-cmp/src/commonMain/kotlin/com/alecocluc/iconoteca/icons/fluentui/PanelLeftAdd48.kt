package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftAdd48: ImageVector
    get() {
        if (_PanelLeftAdd48 != null) {
            return _PanelLeftAdd48!!
        }
        _PanelLeftAdd48 = ImageVector.Builder(
            name = "PanelLeftAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 7f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 13.25f)
                verticalLineToRelative(21.5f)
                curveTo(4f, 38.2f, 6.8f, 41f, 10.25f, 41f)
                horizontalLineToRelative(13.21f)
                curveToRelative(-0.4f, -0.79f, -0.74f, -1.63f, -0.98f, -2.5f)
                horizontalLineToRelative(-4.23f)
                verticalLineToRelative(-29f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(10.49f)
                curveToRelative(0.9f, 0.52f, 1.75f, 1.16f, 2.5f, 1.88f)
                verticalLineTo(13.25f)
                curveTo(44f, 9.8f, 41.2f, 7f, 37.75f, 7f)
                horizontalLineToRelative(-27.5f)
                close()
                moveTo(6.5f, 13.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(29f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-21.5f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-10f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PanelLeftAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftAdd48: ImageVector? = null
