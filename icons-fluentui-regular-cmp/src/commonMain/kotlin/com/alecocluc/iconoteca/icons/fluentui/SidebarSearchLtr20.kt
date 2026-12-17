package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SidebarSearchLtr20: ImageVector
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
                lineToRelative(-0.44f, -0.44f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(2.76f)
                curveToRelative(-0.36f, 0.12f, -0.7f, 0.3f, -1f, 0.5f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(5.3f, 9.1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.3f, 14.6f)
                close()
                moveToRelative(-2.8f, 0.4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(8f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _SidebarSearchLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _SidebarSearchLtr20: ImageVector? = null
