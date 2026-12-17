package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleHintHalfVertical24: ImageVector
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
                moveTo(11.78f, 3.25f)
                arcToRelative(8.75f, 8.75f, 0f, true, false, 1.93f, 17.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.29f, 1.47f)
                arcToRelative(10.3f, 10.3f, 0f, false, true, -9.6f, -3.17f)
                arcTo(10.25f, 10.25f, 0f, false, true, 14f, 1.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.3f, 1.48f)
                arcToRelative(8.8f, 8.8f, 0f, false, false, -1.92f, -0.17f)
                close()
                moveToRelative(5.92f, 0.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.84f, 1.24f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 2.42f, 2.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, -0.84f)
                arcToRelative(10.3f, 10.3f, 0f, false, false, -2.82f, -2.82f)
                close()
                moveTo(22.05f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.47f, 0.3f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 0f, 3.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.47f, 0.3f)
                arcToRelative(10.3f, 10.3f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-1.53f, 7.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.24f, -0.84f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, -2.42f, 2.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.84f, 1.24f)
                arcToRelative(10.3f, 10.3f, 0f, false, false, 2.82f, -2.82f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical24: ImageVector? = null
