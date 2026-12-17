package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SidebarSearchRtl20: ImageVector
    get() {
        if (_SidebarSearchRtl20 != null) {
            return _SidebarSearchRtl20!!
        }
        _SidebarSearchRtl20 = ImageVector.Builder(
            name = "SidebarSearchRtl20",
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
                verticalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -4.5f, 4.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(3f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(10f, 6f)
                curveToRelative(0f, 0.79f, -0.26f, 1.51f, -0.7f, 2.1f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.6f, 15.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.4f, -2.8f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _SidebarSearchRtl20!!
    }

@Suppress("ObjectPropertyName")
private var _SidebarSearchRtl20: ImageVector? = null
