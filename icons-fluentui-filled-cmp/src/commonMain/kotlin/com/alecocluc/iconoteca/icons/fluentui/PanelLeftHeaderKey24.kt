package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeaderKey24: ImageVector
    get() {
        if (_PanelLeftHeaderKey24 != null) {
            return _PanelLeftHeaderKey24!!
        }
        _PanelLeftHeaderKey24 = ImageVector.Builder(
            name = "PanelLeftHeaderKey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(-0.45f, -0.3f, -0.96f, -0.52f, -1.5f, -0.64f)
                verticalLineToRelative(-0.61f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(3.09f)
                lineToRelative(-1.08f, 1.07f)
                curveToRelative(-0.12f, 0.13f, -0.23f, 0.27f, -0.31f, 0.43f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(9.5f, 9f)
                horizontalLineToRelative(11f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(9.5f)
                verticalLineTo(9f)
                close()
                moveToRelative(10f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -3.38f, -2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.15f, 0.12f)
                lineToRelative(-3.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                verticalLineToRelative(1.44f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(1.5f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PanelLeftHeaderKey24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeaderKey24: ImageVector? = null
