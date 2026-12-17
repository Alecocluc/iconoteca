package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PushPinSimple: ImageVector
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
                moveTo(216f, 172f)
                horizontalLineTo(203.36f)
                lineTo(180.77f, 44f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(75.23f)
                lineTo(52.64f, 172f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(84f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(83.36f, 44f)
                horizontalLineToRelative(89.28f)
                lineToRelative(22.59f, 128f)
                horizontalLineTo(60.77f)
                close()
            }
        }.build()
        return _PushPinSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimple: ImageVector? = null
