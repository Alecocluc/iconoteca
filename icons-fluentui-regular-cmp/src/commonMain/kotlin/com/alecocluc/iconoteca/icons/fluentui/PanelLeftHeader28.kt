package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftHeader28: ImageVector
    get() {
        if (_PanelLeftHeader28 != null) {
            return _PanelLeftHeader28!!
        }
        _PanelLeftHeader28 = ImageVector.Builder(
            name = "PanelLeftHeader28",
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
                verticalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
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
                moveToRelative(4.75f, 6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(11.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(-14f)
                close()
                moveToRelative(14f, -1.5f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(10.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _PanelLeftHeader28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader28: ImageVector? = null
