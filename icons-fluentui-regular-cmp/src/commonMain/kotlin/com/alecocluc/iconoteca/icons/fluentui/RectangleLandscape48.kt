package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectangleLandscape48: ImageVector
    get() {
        if (_RectangleLandscape48 != null) {
            return _RectangleLandscape48!!
        }
        _RectangleLandscape48 = ImageVector.Builder(
            name = "RectangleLandscape48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14.25f)
                curveTo(4f, 10.8f, 6.8f, 8f, 10.25f, 8f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 8f, 44f, 10.8f, 44f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(44f, 37.2f, 41.2f, 40f, 37.75f, 40f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 33.75f)
                verticalLineToRelative(-19.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-27.5f)
                close()
            }
        }.build()
        return _RectangleLandscape48!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleLandscape48: ImageVector? = null
