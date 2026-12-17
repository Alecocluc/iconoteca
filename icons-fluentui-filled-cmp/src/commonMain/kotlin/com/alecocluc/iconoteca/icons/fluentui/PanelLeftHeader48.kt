package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftHeader48: ImageVector
    get() {
        if (_PanelLeftHeader48 != null) {
            return _PanelLeftHeader48!!
        }
        _PanelLeftHeader48 = ImageVector.Builder(
            name = "PanelLeftHeader48",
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
                moveTo(41.5f, 34.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-19.5f)
                verticalLineToRelative(-18f)
                horizontalLineTo(41.5f)
                verticalLineToRelative(14.25f)
                close()
                moveToRelative(0f, -16.75f)
                horizontalLineTo(18.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _PanelLeftHeader48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftHeader48: ImageVector? = null
