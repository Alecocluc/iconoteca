package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightExpand20: ImageVector
    get() {
        if (_PanelRightExpand20 != null) {
            return _PanelRightExpand20!!
        }
        _PanelRightExpand20 = ImageVector.Builder(
            name = "PanelRightExpand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.82f, 10.5f)
                lineToRelative(1f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.76f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.76f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.76f)
                lineToRelative(-1f, 0.87f)
                horizontalLineToRelative(3.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.82f)
                close()
                moveTo(18f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-4f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _PanelRightExpand20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightExpand20: ImageVector? = null
