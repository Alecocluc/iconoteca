package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gesture24: ImageVector
    get() {
        if (_Gesture24 != null) {
            return _Gesture24!!
        }
        _Gesture24 = ImageVector.Builder(
            name = "Gesture24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveTo(7f, 4f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(12.35f)
                lineToRelative(8.01f, 3.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, 1.77f)
                lineToRelative(-0.11f, 0.06f)
                lineToRelative(-14f, 6.97f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1.74f)
                lineToRelative(0.1f, -0.06f)
                lineToRelative(11.98f, -5.95f)
                lineToRelative(-10.9f, -4.22f)
                curveToRelative(-0.99f, -0.38f, -0.76f, -1.82f, 0.25f, -1.92f)
                lineTo(7f, 4f)
                horizontalLineToRelative(10f)
                horizontalLineTo(7f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _Gesture24!!
    }

@Suppress("ObjectPropertyName")
private var _Gesture24: ImageVector? = null
