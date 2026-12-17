package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelRightCursor24: ImageVector
    get() {
        if (_PanelRightCursor24 != null) {
            return _PanelRightCursor24!!
        }
        _PanelRightCursor24 = ImageVector.Builder(
            name = "PanelRightCursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 4f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.42f, -0.08f, 0.81f, -0.22f, 1.18f)
                lineToRelative(-5.73f, -6.35f)
                curveToRelative(-0.4f, -0.44f, -0.98f, -0.65f, -1.55f, -0.56f)
                verticalLineTo(5.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(13f)
                verticalLineTo(20f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-4.26f, 8.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.2f)
                lineToRelative(6.37f, 7.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.23f)
                lineToRelative(-3.54f, -0.88f)
                lineToRelative(-2.03f, 3.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.42f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.59f, 0.49f, -0.7f)
                close()
            }
        }.build()
        return _PanelRightCursor24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightCursor24: ImageVector? = null
