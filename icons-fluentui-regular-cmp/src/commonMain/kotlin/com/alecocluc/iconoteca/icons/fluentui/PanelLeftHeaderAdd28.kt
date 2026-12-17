package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeaderAdd28: ImageVector
    get() {
        if (_PanelLeftHeaderAdd28 != null) {
            return _PanelLeftHeaderAdd28!!
        }
        _PanelLeftHeaderAdd28 = ImageVector.Builder(
            name = "PanelLeftHeaderAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(7.65f)
                curveToRelative(-0.44f, -0.48f, -0.95f, -0.9f, -1.5f, -1.25f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(-14f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2.57f)
                curveToRelative(0.07f, 0.52f, 0.19f, 1.02f, 0.36f, 1.5f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(22.5f, 0f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(10.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(14f)
                verticalLineTo(7.75f)
                close()
                moveTo(5.75f, 5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(9f)
                verticalLineToRelative(-16f)
                horizontalLineTo(5.75f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PanelLeftHeaderAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeaderAdd28: ImageVector? = null
