package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeft48: ImageVector
    get() {
        if (_PanelLeft48 != null) {
            return _PanelLeft48!!
        }
        _PanelLeft48 = ImageVector.Builder(
            name = "PanelLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 7f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 13.25f)
                verticalLineToRelative(21.5f)
                curveTo(4f, 38.2f, 6.8f, 41f, 10.25f, 41f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 41f, 44f, 38.2f, 44f, 34.75f)
                verticalLineToRelative(-21.5f)
                curveTo(44f, 9.8f, 41.2f, 7f, 37.75f, 7f)
                horizontalLineToRelative(-27.5f)
                close()
                moveTo(6.5f, 13.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(29f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-21.5f)
                close()
                moveTo(18.25f, 38.5f)
                verticalLineToRelative(-29f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-19.5f)
                close()
            }
        }.build()
        return _PanelLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeft48: ImageVector? = null
