package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OpenOff28: ImageVector
    get() {
        if (_OpenOff28 != null) {
            return _OpenOff28!!
        }
        _OpenOff28 = ImageVector.Builder(
            name = "OpenOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.28f, 2.22f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-1.54f, -1.54f)
                curveToRelative(-0.7f, 0.48f, -1.53f, 0.76f, -2.43f, 0.76f)
                horizontalLineTo(7.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 20.75f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.9f, 0.28f, -1.74f, 0.76f, -2.43f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
                moveToRelative(18.81f, 20.93f)
                lineTo(4.85f, 5.91f)
                curveToRelative(-0.22f, 0.4f, -0.35f, 0.85f, -0.35f, 1.34f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.49f, 0f, 0.94f, -0.13f, 1.34f, -0.35f)
                close()
                moveTo(6.3f, 3.11f)
                lineTo(7.7f, 4.5f)
                horizontalLineToRelative(4.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.33f, 0f, -0.65f, 0.04f, -0.96f, 0.1f)
                close()
                moveToRelative(18.6f, 18.6f)
                lineToRelative(-1.39f, -1.4f)
                verticalLineToRelative(-4.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.33f, -0.04f, 0.65f, -0.1f, 0.96f)
                close()
                moveTo(15.5f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(-6.22f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(6.22f, -6.22f)
                horizontalLineToRelative(-6.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _OpenOff28!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff28: ImageVector? = null
