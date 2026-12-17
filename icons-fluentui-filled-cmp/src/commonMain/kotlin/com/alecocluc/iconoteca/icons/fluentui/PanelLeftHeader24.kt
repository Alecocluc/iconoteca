package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeader24: ImageVector
    get() {
        if (_PanelLeftHeader24 != null) {
            return _PanelLeftHeader24!!
        }
        _PanelLeftHeader24 = ImageVector.Builder(
            name = "PanelLeftHeader24",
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
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(18.5f, 0f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(9.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(11f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(0f, 3.25f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(9.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(10.5f)
                close()
            }
        }.build()
        return _PanelLeftHeader24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader24: ImageVector? = null
