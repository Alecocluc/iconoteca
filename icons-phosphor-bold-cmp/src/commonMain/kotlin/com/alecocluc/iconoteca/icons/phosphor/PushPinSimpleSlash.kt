package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PushPinSimpleSlash: ImageVector
    get() {
        if (_PushPinSimpleSlash != null) {
            return _PushPinSimpleSlash!!
        }
        _PushPinSimpleSlash = ImageVector.Builder(
            name = "PushPinSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.88f, 207.93f)
                lineToRelative(-160f, -176f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(62f, 73.19f)
                lineTo(45.93f, 164f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(26.33f)
                lineToRelative(32.79f, 36.07f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(70.3f, 164f)
                lineTo(82.37f, 95.64f)
                lineTo(144.51f, 164f)
                close()
                moveTo(90.06f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-1.7f)
                lineToRelative(15.33f, 86.84f)
                arcToRelative(12f, 12f, 0f, false, true, -9.73f, 13.91f)
                arcToRelative(12.59f, 12.59f, 0f, false, true, -2.1f, 0.18f)
                arcTo(12f, 12f, 0f, false, true, 182f, 143f)
                lineTo(165.93f, 52f)
                horizontalLineTo(102.06f)
                arcTo(12f, 12f, 0f, false, true, 90.06f, 40f)
                close()
            }
        }.build()
        return _PushPinSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimpleSlash: ImageVector? = null
