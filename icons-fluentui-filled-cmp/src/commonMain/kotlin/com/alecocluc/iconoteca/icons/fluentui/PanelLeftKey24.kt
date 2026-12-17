package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftKey24: ImageVector
    get() {
        if (_PanelLeftKey24 != null) {
            return _PanelLeftKey24!!
        }
        _PanelLeftKey24 = ImageVector.Builder(
            name = "PanelLeftKey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(5.95f)
                curveToRelative(0.08f, -0.16f, 0.19f, -0.3f, 0.31f, -0.43f)
                lineToRelative(1.08f, -1.07f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(9.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.86f)
                curveToRelative(0.54f, 0.13f, 1.05f, 0.35f, 1.5f, 0.65f)
                verticalLineTo(7.25f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.44f)
                curveToRelative(0f, -0.2f, 0.08f, -0.39f, 0.22f, -0.53f)
                lineToRelative(3.75f, -3.75f)
                lineToRelative(0.15f, -0.12f)
                arcTo(3.5f, 3.5f, 0f, true, true, 23f, 15.5f)
                close()
                moveToRelative(-3f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PanelLeftKey24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftKey24: ImageVector? = null
