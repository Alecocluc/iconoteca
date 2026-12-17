package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BellRinging: ImageVector
    get() {
        if (_BellRinging != null) {
            return _BellRinging!!
        }
        _BellRinging = ImageVector.Builder(
            name = "BellRinging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.05f, 69.33f)
                arcTo(6f, 6f, 0f, false, true, 215f, 66.76f)
                arcTo(96f, 96f, 0f, false, false, 180.8f, 29.08f)
                arcToRelative(6f, 6f, 0f, false, true, 6.4f, -10.15f)
                arcToRelative(109.26f, 109.26f, 0f, false, true, 38.41f, 42.31f)
                arcTo(6f, 6f, 0f, false, true, 223.05f, 69.33f)
                close()
                moveTo(41f, 66.76f)
                arcTo(96f, 96f, 0f, false, true, 75.2f, 29.08f)
                arcToRelative(6f, 6f, 0f, false, false, -6.4f, -10.15f)
                arcTo(109.26f, 109.26f, 0f, false, false, 30.39f, 61.24f)
                arcTo(6f, 6f, 0f, true, false, 41f, 66.76f)
                close()
                moveToRelative(179f, 110.18f)
                arcTo(14f, 14f, 0f, false, true, 208f, 198f)
                horizontalLineToRelative(-42.5f)
                arcToRelative(38f, 38f, 0f, false, true, -75f, 0f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -12.06f, -21.06f)
                curveTo(45.13f, 161.09f, 50f, 138.63f, 50f, 112f)
                arcToRelative(78f, 78f, 0f, false, true, 156f, 0f)
                curveTo(206f, 139f, 210.74f, 160.86f, 220.08f, 176.94f)
                close()
                moveTo(153.29f, 198f)
                horizontalLineTo(102.71f)
                arcToRelative(26f, 26f, 0f, false, false, 50.58f, 0f)
                close()
                moveToRelative(56.42f, -15f)
                curveTo(199.29f, 165f, 194f, 141.15f, 194f, 112f)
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
        return _BellRinging!!
    }

@Suppress("ObjectPropertyName")
private var _BellRinging: ImageVector? = null
