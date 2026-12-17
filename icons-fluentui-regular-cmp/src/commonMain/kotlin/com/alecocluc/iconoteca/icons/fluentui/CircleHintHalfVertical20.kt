package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleHintHalfVertical20: ImageVector
    get() {
        if (_CircleHintHalfVertical20 != null) {
            return _CircleHintHalfVertical20!!
        }
        _CircleHintHalfVertical20 = ImageVector.Builder(
            name = "CircleHintHalfVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.44f, 2.15f)
                arcToRelative(7.95f, 7.95f, 0f, false, false, -6.34f, 6.6f)
                arcToRelative(8.06f, 8.06f, 0f, false, false, 3.46f, 7.9f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, 6f, 1.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, -0.97f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, -13.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.2f, -0.99f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -3.12f, 0f)
                close()
                moveToRelative(6f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.55f, 0.83f)
                arcToRelative(7.04f, 7.04f, 0f, false, true, 1.93f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.83f, -0.56f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -2.2f, -2.2f)
                close()
                moveToRelative(3.4f, 5.09f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.97f, 0.2f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, 0f, 2.73f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.2f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, 0f, -3.13f)
                close()
                moveToRelative(-1.19f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.83f, -0.55f)
                arcToRelative(7.04f, 7.04f, 0f, false, true, -1.93f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.55f, 0.83f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, 2.21f, -2.2f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical20: ImageVector? = null
