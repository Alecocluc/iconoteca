package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.UsbOff24: ImageVector
    get() {
        if (_UsbOff24 != null) {
            return _UsbOff24!!
        }
        _UsbOff24 = ImageVector.Builder(
            name = "UsbOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-6.74f, -6.74f)
                lineToRelative(-0.5f, 0.45f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13f, 16.6f)
                verticalLineToRelative(1.67f)
                arcToRelative(2f, 2f, 0f, true, true, -2.03f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.46f, -0.8f)
                lineToRelative(-4.38f, -4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 10.89f)
                verticalLineToRelative(-0.17f)
                arcTo(2f, 2f, 0f, false, true, 5.94f, 7f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(8f, 9.06f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1.67f)
                verticalLineToRelative(0.17f)
                curveToRelative(0f, 0.42f, 0.18f, 0.82f, 0.49f, 1.1f)
                lineTo(11f, 15.24f)
                verticalLineToRelative(-3.17f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(19.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.13f, 2.48f)
                lineToRelative(-1.68f, 1.53f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(16.5f, 10f)
                curveToRelative(0.29f, -0.26f, 0.46f, -0.62f, 0.49f, -1f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-7.9f, -3.63f)
                curveToRelative(0.3f, -0.49f, 1f, -0.49f, 1.3f, 0f)
                lineToRelative(1.5f, 2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 13.5f, 5f)
                horizontalLineTo(13f)
                verticalLineToRelative(4.82f)
                lineToRelative(-2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.64f, -1.14f)
                lineToRelative(1.5f, -2.5f)
                close()
            }
        }.build()
        return _UsbOff24!!
    }

@Suppress("ObjectPropertyName")
private var _UsbOff24: ImageVector? = null
