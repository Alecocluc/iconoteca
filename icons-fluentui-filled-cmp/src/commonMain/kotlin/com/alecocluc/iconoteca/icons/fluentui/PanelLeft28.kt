package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeft28: ImageVector
    get() {
        if (_PanelLeft28 != null) {
            return _PanelLeft28!!
        }
        _PanelLeft28 = ImageVector.Builder(
            name = "PanelLeft28",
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
                moveTo(22.25f, 21.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(11.75f)
                close()
            }
        }.build()
        return _PanelLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeft28: ImageVector? = null
