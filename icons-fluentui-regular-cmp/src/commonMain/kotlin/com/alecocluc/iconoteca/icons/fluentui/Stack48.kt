package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stack48: ImageVector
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
                moveTo(8.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 28.1f, 5.9f, 30f, 8.25f, 30f)
                horizontalLineToRelative(21.5f)
                curveTo(32.1f, 30f, 34f, 28.1f, 34f, 25.75f)
                verticalLineToRelative(-13.5f)
                curveTo(34f, 9.9f, 32.1f, 8f, 29.75f, 8f)
                horizontalLineTo(8.25f)
                close()
                moveTo(6.5f, 12.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-13.5f)
                close()
                moveTo(13.25f, 35f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.87f, -2.5f)
                horizontalLineToRelative(20.37f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 6.75f, -6.75f)
                verticalLineTo(13.38f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 2.5f, 3.87f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 5.1f, -4.14f, 9.25f, -9.25f, 9.25f)
                horizontalLineToRelative(-16.5f)
                close()
                moveToRelative(5f, 5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.87f, -2.5f)
                horizontalLineToRelative(15.37f)
                curveToRelative(6.49f, 0f, 11.75f, -5.26f, 11.75f, -11.75f)
                verticalLineToRelative(-7.37f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 2.5f, 3.87f)
                verticalLineToRelative(3.5f)
                curveTo(44f, 33.62f, 37.62f, 40f, 29.75f, 40f)
                horizontalLineToRelative(-11.5f)
                close()
            }
        }.build()
        return _Stack48!!
    }

@Suppress("ObjectPropertyName")
private var _Stack48: ImageVector? = null
