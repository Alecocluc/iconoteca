package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.UsbPlug20: ImageVector
    get() {
        if (_UsbPlug20 != null) {
            return _UsbPlug20!!
        }
        _UsbPlug20 = ImageVector.Builder(
            name = "UsbPlug20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.08f)
                curveTo(14.14f, 6f, 15f, 6.85f, 15f, 7.91f)
                verticalLineToRelative(5.18f)
                curveToRelative(0f, 1.06f, -0.86f, 1.91f, -1.92f, 1.91f)
                horizontalLineTo(12f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(6.92f)
                arcTo(1.92f, 1.92f, 0f, false, true, 5f, 13.09f)
                verticalLineTo(7.9f)
                curveTo(5f, 6.85f, 5.86f, 6f, 6.92f, 6f)
                horizontalLineTo(7f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(5.58f, 12f)
                curveToRelative(0.51f, 0f, 0.92f, -0.41f, 0.92f, -0.91f)
                verticalLineTo(7.9f)
                curveToRelative(0f, -0.5f, -0.4f, -0.91f, -0.92f, -0.91f)
                horizontalLineTo(6.92f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, -0.92f, 0.91f)
                verticalLineToRelative(5.18f)
                curveToRelative(0f, 0.5f, 0.4f, 0.91f, 0.92f, 0.91f)
                horizontalLineToRelative(6.16f)
                close()
                moveTo(12f, 6f)
                verticalLineTo(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _UsbPlug20!!
    }

@Suppress("ObjectPropertyName")
private var _UsbPlug20: ImageVector? = null
