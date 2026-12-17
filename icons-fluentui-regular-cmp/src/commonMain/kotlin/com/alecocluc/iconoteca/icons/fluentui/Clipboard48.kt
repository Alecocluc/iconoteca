package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clipboard48: ImageVector
    get() {
        if (_Clipboard48 != null) {
            return _Clipboard48!!
        }
        _Clipboard48 = ImageVector.Builder(
            name = "Clipboard48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.19f, 9.5f)
                horizontalLineToRelative(-3.94f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(28.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-28.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.94f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.06f, 3f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.06f, -3f)
                close()
                moveTo(31.8f, 7f)
                horizontalLineToRelative(3.94f)
                curveTo(38.1f, 7f, 40f, 8.9f, 40f, 11.25f)
                verticalLineToRelative(28.5f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineToRelative(-28.5f)
                curveTo(8f, 8.9f, 9.9f, 7f, 12.25f, 7f)
                horizontalLineToRelative(3.94f)
                curveToRelative(0.53f, -1.74f, 2.15f, -3f, 4.06f, -3f)
                horizontalLineToRelative(7.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.06f, 3f)
                close()
                moveTo(18.5f, 8.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
            }
        }.build()
        return _Clipboard48!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard48: ImageVector? = null
