package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightCursor24: ImageVector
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
                moveTo(22f, 7.25f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineTo(13f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(9.25f)
                verticalLineToRelative(5.52f)
                curveToRelative(0.55f, -0.08f, 1.1f, 0.1f, 1.5f, 0.5f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.26f)
                lineToRelative(1.28f, 1.42f)
                curveToRelative(0.14f, -0.37f, 0.22f, -0.76f, 0.22f, -1.18f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(-7.51f, 4.8f)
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
