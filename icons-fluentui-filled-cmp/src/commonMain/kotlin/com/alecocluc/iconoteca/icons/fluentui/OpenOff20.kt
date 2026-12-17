package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenOff20: ImageVector
    get() {
        if (_OpenOff20 != null) {
            return _OpenOff20!!
        }
        _OpenOff20 = ImageVector.Builder(
            name = "OpenOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.85f, 2.15f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.48f, -1.48f)
                curveToRelative(-0.54f, 0.4f, -1.2f, 0.63f, -1.92f, 0.63f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 13.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.72f, 0.23f, -1.38f, 0.63f, -1.92f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                close()
                moveToRelative(11.73f, 13.14f)
                lineTo(4.71f, 5.42f)
                curveToRelative(-0.13f, 0.25f, -0.21f, 0.53f, -0.21f, 0.83f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.3f, 0f, 0.59f, -0.08f, 0.83f, -0.21f)
                close()
                moveToRelative(-4.01f, -6.85f)
                lineToRelative(0.99f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.22f, -0.16f)
                lineToRelative(3.72f, -3.72f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.19f)
                lineToRelative(-3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.15f, 0.22f)
                close()
                moveToRelative(6.28f, 6.29f)
                lineToRelative(-1.35f, -1.35f)
                verticalLineToRelative(-1.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.34f, -0.05f, 0.67f, -0.15f, 0.98f)
                close()
                moveTo(5.27f, 3.15f)
                lineTo(6.62f, 4.5f)
                horizontalLineToRelative(1.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.34f, 0f, -0.67f, 0.05f, -0.98f, 0.15f)
                close()
            }
        }.build()
        return _OpenOff20!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff20: ImageVector? = null
