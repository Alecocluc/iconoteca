package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRight48: ImageVector
    get() {
        if (_PanelRight48 != null) {
            return _PanelRight48!!
        }
        _PanelRight48 = ImageVector.Builder(
            name = "PanelRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.75f, 7f)
                curveTo(41.2f, 7f, 44f, 9.8f, 44f, 13.25f)
                verticalLineToRelative(21.5f)
                curveTo(44f, 38.2f, 41.2f, 41f, 37.75f, 41f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineToRelative(-21.5f)
                curveTo(4f, 9.8f, 6.8f, 7f, 10.25f, 7f)
                horizontalLineToRelative(27.5f)
                close()
                moveToRelative(3.75f, 6.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(29f)
                horizontalLineToRelative(5.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-21.5f)
                close()
                moveTo(29.75f, 38.5f)
                verticalLineToRelative(-29f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(19.5f)
                close()
            }
        }.build()
        return _PanelRight48!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRight48: ImageVector? = null
