package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelRightCursor20: ImageVector
    get() {
        if (_PanelRightCursor20 != null) {
            return _PanelRightCursor20!!
        }
        _PanelRightCursor20 = ImageVector.Builder(
            name = "PanelRightCursor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.53f, -0.14f, 1.02f, -0.38f, 1.45f)
                lineToRelative(-5.06f, -5.01f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 9f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-3.14f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.35f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(2f, -2.65f)
                lineToRelative(3.5f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.84f)
                lineToRelative(-6f, -5.94f)
                close()
            }
        }.build()
        return _PanelRightCursor20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightCursor20: ImageVector? = null
