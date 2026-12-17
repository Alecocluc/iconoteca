package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Usb16: ImageVector
    get() {
        if (_Usb16 != null) {
            return _Usb16!!
        }
        _Usb16 = ImageVector.Builder(
            name = "Usb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.58f, 0.72f)
                curveToRelative(0.2f, -0.3f, 0.64f, -0.3f, 0.84f, 0f)
                lineToRelative(1f, 1.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 3f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(5.36f)
                lineToRelative(1.99f, -1.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.26f, -0.56f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(0.57f)
                curveToRelative(0f, 0.65f, -0.28f, 1.27f, -0.78f, 1.7f)
                lineToRelative(-2.71f, 2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.26f, 0.57f)
                verticalLineToRelative(1.51f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.62f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.14f, -0.16f)
                lineTo(4.28f, 9.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.78f, -1.7f)
                verticalLineToRelative(-0.82f)
                arcTo(1.25f, 1.25f, 0f, false, true, 4.25f, 5f)
                arcTo(1.25f, 1.25f, 0f, false, true, 5f, 7.25f)
                verticalLineToRelative(0.82f)
                curveToRelative(0f, 0.21f, 0.1f, 0.42f, 0.26f, 0.56f)
                lineToRelative(1.99f, 1.73f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, -0.78f)
                lineToRelative(1f, -1.5f)
                close()
            }
        }.build()
        return _Usb16!!
    }

@Suppress("ObjectPropertyName")
private var _Usb16: ImageVector? = null
