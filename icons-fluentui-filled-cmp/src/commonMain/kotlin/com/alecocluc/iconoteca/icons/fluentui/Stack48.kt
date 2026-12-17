package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stack48: ImageVector
    get() {
        if (_Stack48 != null) {
            return _Stack48!!
        }
        _Stack48 = ImageVector.Builder(
            name = "Stack48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.25f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(21.5f)
                curveTo(32.1f, 8f, 34f, 9.9f, 34f, 12.25f)
                verticalLineToRelative(13.5f)
                curveTo(34f, 28.1f, 32.1f, 30f, 29.75f, 30f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 25.75f)
                verticalLineToRelative(-13.5f)
                close()
                moveTo(9.38f, 32.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.87f, 2.5f)
                horizontalLineToRelative(16.5f)
                curveToRelative(5.1f, 0f, 9.25f, -4.14f, 9.25f, -9.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.72f, -1.03f, -3.2f, -2.5f, -3.87f)
                verticalLineToRelative(12.37f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -6.75f, 6.75f)
                horizontalLineTo(9.37f)
                close()
                moveToRelative(5f, 5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.87f, 2.5f)
                horizontalLineToRelative(11.5f)
                curveTo(37.62f, 40f, 44f, 33.62f, 44f, 25.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -1.72f, -1.03f, -3.2f, -2.5f, -3.87f)
                verticalLineToRelative(7.37f)
                curveToRelative(0f, 6.49f, -5.26f, 11.75f, -11.75f, 11.75f)
                horizontalLineTo(14.37f)
                close()
            }
        }.build()
        return _Stack48!!
    }

@Suppress("ObjectPropertyName")
private var _Stack48: ImageVector? = null
