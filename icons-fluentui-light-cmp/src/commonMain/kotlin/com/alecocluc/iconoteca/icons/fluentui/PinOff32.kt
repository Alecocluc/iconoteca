package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PinOff32: ImageVector
    get() {
        if (_PinOff32 != null) {
            return _PinOff32!!
        }
        _PinOff32 = ImageVector.Builder(
            name = "PinOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(9.15f, 9.16f)
                lineToRelative(-4.87f, 1.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.61f, 2.5f)
                lineToRelative(4.72f, 4.72f)
                lineTo(4f, 27.29f)
                verticalLineTo(28f)
                horizontalLineToRelative(0.7f)
                lineToRelative(6.55f, -6.54f)
                lineToRelative(4.73f, 4.72f)
                curveToRelative(0.8f, 0.8f, 2.15f, 0.47f, 2.49f, -0.6f)
                lineToRelative(1.52f, -4.88f)
                lineToRelative(9.16f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-27f, -27f)
                close()
                moveTo(19.2f, 19.9f)
                lineToRelative(-1.67f, 5.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.84f, 0.2f)
                lineTo(6.52f, 15.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, -0.84f)
                lineToRelative(5.38f, -1.67f)
                lineToRelative(7.1f, 7.1f)
                close()
                moveToRelative(1.81f, -0.82f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.1f, 0.05f)
                lineToRelative(-0.72f, -0.72f)
                curveToRelative(0.12f, -0.1f, 0.25f, -0.17f, 0.39f, -0.24f)
                lineToRelative(6.97f, -3.33f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.72f, -3.99f)
                lineToRelative(-6.73f, -7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.02f, 0.58f)
                lineToRelative(-3.68f, 7.07f)
                lineToRelative(-0.22f, 0.34f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(0.05f, -0.09f)
                lineToRelative(3.69f, -7.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.62f, -0.8f)
                lineToRelative(6.73f, 6.99f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.01f, 5.58f)
                lineTo(21f, 19.08f)
                close()
            }
        }.build()
        return _PinOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff32: ImageVector? = null
