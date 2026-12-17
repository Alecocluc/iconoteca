package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SidebarSearchLtr20: ImageVector
    get() {
        if (_SidebarSearchLtr20 != null) {
            return _SidebarSearchLtr20!!
        }
        _SidebarSearchLtr20 = ImageVector.Builder(
            name = "SidebarSearchLtr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.35f, -0.56f)
                lineToRelative(-2f, -2f)
                arcTo(4.49f, 4.49f, 0f, false, false, 5.5f, 8f)
                curveToRelative(-0.93f, 0f, -1.78f, 0.28f, -2.5f, 0.76f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(10f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(-4f, 6f)
                curveToRelative(0f, 0.79f, -0.26f, 1.51f, -0.7f, 2.1f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(7.6f, 15.3f)
                arcTo(3.5f, 3.5f, 0f, true, true, 9f, 12.5f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _SidebarSearchLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _SidebarSearchLtr20: ImageVector? = null
