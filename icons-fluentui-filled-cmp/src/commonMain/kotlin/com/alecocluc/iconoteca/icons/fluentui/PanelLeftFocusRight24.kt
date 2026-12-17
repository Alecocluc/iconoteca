package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftFocusRight24: ImageVector
    get() {
        if (_PanelLeftFocusRight24 != null) {
            return _PanelLeftFocusRight24!!
        }
        _PanelLeftFocusRight24 = ImageVector.Builder(
            name = "PanelLeftFocusRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 20f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 4f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 20f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(8f, 5.5f)
                verticalLineToRelative(13f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _PanelLeftFocusRight24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftFocusRight24: ImageVector? = null
