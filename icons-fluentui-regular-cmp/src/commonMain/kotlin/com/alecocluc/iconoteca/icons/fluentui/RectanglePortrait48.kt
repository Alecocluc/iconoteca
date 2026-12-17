package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectanglePortrait48: ImageVector
    get() {
        if (_RectanglePortrait48 != null) {
            return _RectanglePortrait48!!
        }
        _RectanglePortrait48 = ImageVector.Builder(
            name = "RectanglePortrait48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 44f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(8f, 6.8f, 10.8f, 4f, 14.25f, 4f)
                horizontalLineToRelative(19.5f)
                curveTo(37.2f, 4f, 40f, 6.8f, 40f, 10.25f)
                verticalLineToRelative(27.5f)
                curveTo(40f, 41.2f, 37.2f, 44f, 33.75f, 44f)
                horizontalLineToRelative(-19.5f)
                close()
                moveToRelative(-3.75f, -6.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(27.5f)
                close()
            }
        }.build()
        return _RectanglePortrait48!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait48: ImageVector? = null
