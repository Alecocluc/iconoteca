package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PushPinSimple: ImageVector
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
                moveTo(224f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(136f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(9.29f)
                lineTo(70.46f, 48f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-6.46f)
                lineToRelative(21.17f, 120f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 176f)
                close()
            }
        }.build()
        return _PushPinSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimple: ImageVector? = null
