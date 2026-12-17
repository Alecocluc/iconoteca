package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PushPinSimple: ImageVector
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
                moveTo(216f, 164f)
                horizontalLineToRelative(-5.93f)
                lineTo(190.3f, 52f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(1.7f)
                lineTo(45.93f, 164f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(90.07f, 52f)
                horizontalLineToRelative(75.86f)
                lineTo(185.7f, 164f)
                horizontalLineTo(70.3f)
                close()
            }
        }.build()
        return _PushPinSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimple: ImageVector? = null
