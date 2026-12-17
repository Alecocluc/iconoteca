package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bot48: ImageVector
    get() {
        if (_Bot48 != null) {
            return _Bot48!!
        }
        _Bot48 = ImageVector.Builder(
            name = "Bot48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 11f, 11.25f)
                verticalLineToRelative(8.5f)
                curveTo(11f, 22.1f, 12.9f, 24f, 15.25f, 24f)
                horizontalLineToRelative(17.5f)
                curveTo(35.1f, 24f, 37f, 22.1f, 37f, 19.75f)
                verticalLineToRelative(-8.5f)
                curveTo(37f, 8.9f, 35.1f, 7f, 32.75f, 7f)
                horizontalLineToRelative(-7.5f)
                verticalLineTo(5.25f)
                close()
                moveTo(19f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(12.5f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(8f, 32.25f)
                curveTo(8f, 29.9f, 9.9f, 28f, 12.25f, 28f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 28f, 40f, 29.9f, 40f, 32.25f)
                verticalLineToRelative(1.05f)
                curveToRelative(0f, 3.15f, -1.53f, 5.89f, -4.34f, 7.79f)
                curveTo(32.9f, 42.95f, 28.94f, 44f, 24f, 44f)
                reflectiveCurveToRelative(-8.9f, -1.04f, -11.66f, -2.91f)
                curveTo(9.54f, 39.19f, 8f, 36.45f, 8f, 33.3f)
                verticalLineToRelative(-1.05f)
                close()
            }
        }.build()
        return _Bot48!!
    }

@Suppress("ObjectPropertyName")
private var _Bot48: ImageVector? = null
