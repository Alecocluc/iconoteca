package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelTopExpand20: ImageVector
    get() {
        if (_PanelTopExpand20 != null) {
            return _PanelTopExpand20!!
        }
        _PanelTopExpand20 = ImageVector.Builder(
            name = "PanelTopExpand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.5f, 11.17f)
                lineToRelative(0.87f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.66f)
                lineToRelative(-1.75f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0f)
                lineToRelative(-1.75f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.76f, -0.65f)
                lineToRelative(0.87f, 1f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.67f)
                close()
                moveTo(4f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(-1f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5.5f)
                verticalLineTo(8f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _PanelTopExpand20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelTopExpand20: ImageVector? = null
