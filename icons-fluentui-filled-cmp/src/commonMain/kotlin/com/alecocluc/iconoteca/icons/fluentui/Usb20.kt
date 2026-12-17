package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Usb20: ImageVector
    get() {
        if (_Usb20 != null) {
            return _Usb20!!
        }
        _Usb20 = ImageVector.Builder(
            name = "Usb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.37f, 0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.27f, 0f)
                lineToRelative(1.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.64f, 1.14f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(7.33f)
                lineToRelative(2.83f, -2.53f)
                curveToRelative(0.27f, -0.24f, 0.42f, -0.58f, 0.42f, -0.93f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(0.36f)
                curveToRelative(0f, 0.78f, -0.33f, 1.52f, -0.92f, 2.05f)
                lineToRelative(-3.41f, 3.05f)
                curveToRelative(-0.27f, 0.24f, -0.42f, 0.58f, -0.42f, 0.93f)
                verticalLineToRelative(1.26f)
                arcToRelative(2f, 2f, 0f, true, true, -1.7f, 0.08f)
                curveToRelative(-0.05f, -0.1f, -0.13f, -0.19f, -0.22f, -0.27f)
                lineToRelative(-3.41f, -3.05f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.92f, -2.05f)
                verticalLineToRelative(-0.53f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(0.53f)
                curveToRelative(0f, 0.35f, 0.15f, 0.69f, 0.42f, 0.93f)
                lineToRelative(2.83f, 2.53f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -1.14f)
                lineToRelative(1.25f, -2f)
                close()
            }
        }.build()
        return _Usb20!!
    }

@Suppress("ObjectPropertyName")
private var _Usb20: ImageVector? = null
