package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gesture20: ImageVector
    get() {
        if (_Gesture20 != null) {
            return _Gesture20!!
        }
        _Gesture20 = ImageVector.Builder(
            name = "Gesture20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.01f, 4.4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7.8f)
                lineToRelative(8.9f, 4.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.9f)
                lineToRelative(-11f, 5.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.48f, -0.88f)
                lineToRelative(10.12f, -5.44f)
                lineTo(5.29f, 4.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.28f, -0.57f)
                close()
                moveTo(17f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(3.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _Gesture20!!
    }

@Suppress("ObjectPropertyName")
private var _Gesture20: ImageVector? = null
