package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PushPinSimple: ImageVector
    get() {
        if (_PushPinSimple != null) {
            return _PushPinSimple!!
        }
        _PushPinSimple = ImageVector.Builder(
            name = "PushPinSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 170f)
                horizontalLineTo(205f)
                lineTo(183.15f, 46f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8.85f)
                lineTo(51f, 170f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(82f)
                verticalLineToRelative(58f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineToRelative(82f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(85f, 46f)
                horizontalLineTo(171f)
                lineToRelative(21.88f, 124f)
                horizontalLineTo(63.15f)
                close()
            }
        }.build()
        return _PushPinSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimple: ImageVector? = null
