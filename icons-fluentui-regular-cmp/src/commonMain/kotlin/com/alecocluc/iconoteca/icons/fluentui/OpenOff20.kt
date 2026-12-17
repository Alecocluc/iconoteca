package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OpenOff20: ImageVector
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
                lineToRelative(-1.41f, -1.4f)
                curveToRelative(-0.5f, 0.34f, -1.1f, 0.55f, -1.74f, 0.55f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.65f, 0.2f, -1.25f, 0.55f, -1.74f)
                lineToRelative(-1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                close()
                moveToRelative(12.17f, 13.57f)
                lineTo(4.28f, 4.98f)
                arcTo(2f, 2f, 0f, false, false, 4f, 6f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.02f, -0.28f)
                close()
                moveToRelative(1.88f, -0.94f)
                lineToRelative(-0.9f, -0.9f)
                verticalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -0.1f, 0.78f)
                close()
                moveTo(5.22f, 3.1f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 0.1f)
                close()
                moveToRelative(5.78f, 0.4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(-4.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(15.29f, 4f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _OpenOff20!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff20: ImageVector? = null
