package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHintHalfVertical24: ImageVector
    get() {
        if (_CircleHintHalfVertical24 != null) {
            return _CircleHintHalfVertical24!!
        }
        _CircleHintHalfVertical24 = ImageVector.Builder(
            name = "CircleHintHalfVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.8f, 4f)
                arcTo(7.97f, 7.97f, 0f, false, false, 4f, 12.2f)
                arcToRelative(8f, 8f, 0f, false, false, 9.56f, 7.65f)
                arcToRelative(1f, 1f, 0f, true, true, 0.39f, 1.96f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, -9.36f, -3.1f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, 0.43f, -13.87f)
                arcToRelative(9.97f, 9.97f, 0f, false, true, 8.93f, -2.65f)
                arcToRelative(1f, 1f, 0f, true, true, -0.39f, 1.96f)
                arcTo(8.04f, 8.04f, 0f, false, false, 11.8f, 4f)
                close()
                moveToRelative(5.76f, -0.32f)
                arcToRelative(1f, 1f, 0f, false, false, -1.12f, 1.67f)
                arcToRelative(8.05f, 8.05f, 0f, false, true, 2.21f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.67f, -1.1f)
                arcToRelative(10.05f, 10.05f, 0f, false, false, -2.76f, -2.77f)
                close()
                moveToRelative(4.25f, 6.37f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, 0.39f)
                arcToRelative(8.04f, 8.04f, 0f, false, true, 0f, 3.12f)
                arcToRelative(1f, 1f, 0f, true, false, 1.96f, 0.39f)
                arcToRelative(10.05f, 10.05f, 0f, false, false, 0f, -3.9f)
                close()
                moveToRelative(-1.5f, 7.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, -1.1f)
                arcToRelative(8.05f, 8.05f, 0f, false, true, -2.2f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.1f, 1.67f)
                arcToRelative(10.05f, 10.05f, 0f, false, false, 2.77f, -2.76f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical24: ImageVector? = null
