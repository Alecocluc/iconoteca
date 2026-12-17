package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BellSimpleRinging: ImageVector
    get() {
        if (_BellSimpleRinging != null) {
            return _BellSimpleRinging!!
        }
        _BellSimpleRinging = ImageVector.Builder(
            name = "BellSimpleRinging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.92f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 165.92f, 224f)
                close()
                moveTo(225.61f, 61.23f)
                arcToRelative(109.23f, 109.23f, 0f, false, false, -38.41f, -42.3f)
                arcToRelative(6f, 6f, 0f, false, false, -6.4f, 10.14f)
                arcTo(96f, 96f, 0f, false, true, 215f, 66.76f)
                arcToRelative(6f, 6f, 0f, true, false, 10.65f, -5.53f)
                close()
                moveTo(41f, 66.76f)
                arcTo(96f, 96f, 0f, false, true, 75.2f, 29.07f)
                arcToRelative(6f, 6f, 0f, false, false, -6.4f, -10.14f)
                arcToRelative(109.23f, 109.23f, 0f, false, false, -38.41f, 42.3f)
                arcTo(6f, 6f, 0f, true, false, 41f, 66.76f)
                close()
                moveToRelative(179f, 110.17f)
                arcTo(14f, 14f, 0f, false, true, 208f, 198f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -12.06f, -21f)
                curveTo(45.13f, 161.08f, 50f, 138.62f, 50f, 112f)
                arcToRelative(78f, 78f, 0f, false, true, 156f, 0f)
                curveTo(206f, 139f, 210.74f, 160.84f, 220.08f, 176.93f)
                close()
                moveToRelative(-10.37f, 6f)
                curveTo(199.29f, 165f, 194f, 141.14f, 194f, 112f)
                arcToRelative(66f, 66f, 0f, false, false, -132f, 0f)
                curveToRelative(0f, 29.16f, -5.29f, 53f, -15.71f, 71f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.7f, 1f)
                horizontalLineTo(208f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.7f, -1f)
                arcTo(2f, 2f, 0f, false, false, 209.71f, 183f)
                close()
            }
        }.build()
        return _BellSimpleRinging!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleRinging: ImageVector? = null
