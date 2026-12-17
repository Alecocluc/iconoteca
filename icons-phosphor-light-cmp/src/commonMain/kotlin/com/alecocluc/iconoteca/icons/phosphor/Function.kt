package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Function: ImageVector
    get() {
        if (_Function != null) {
            return _Function!!
        }
        _Function = ImageVector.Builder(
            name = "Function",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(170.71f)
                arcToRelative(26f, 26f, 0f, false, false, -25.58f, 21.35f)
                lineTo(135.19f, 122f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(133f)
                lineToRelative(-10.33f, 56.8f)
                arcTo(38f, 38f, 0f, false, true, 85.29f, 222f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(85.29f)
                arcToRelative(26f, 26f, 0f, false, false, 25.58f, -21.35f)
                lineTo(120.81f, 134f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(51f)
                lineToRelative(10.33f, -56.8f)
                arcTo(38f, 38f, 0f, false, true, 170.71f, 34f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 40f)
                close()
            }
        }.build()
        return _Function!!
    }

@Suppress("ObjectPropertyName")
private var _Function: ImageVector? = null
