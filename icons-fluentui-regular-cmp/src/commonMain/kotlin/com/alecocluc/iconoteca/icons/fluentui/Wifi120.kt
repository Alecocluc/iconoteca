package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wifi120: ImageVector
    get() {
        if (_Wifi120 != null) {
            return _Wifi120!!
        }
        _Wifi120 = ImageVector.Builder(
            name = "Wifi120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.83f, 7.38f)
                curveToRelative(0.41f, 0.41f, 0.8f, 0.88f, 1.14f, 1.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.83f, 0.57f)
                arcToRelative(8.61f, 8.61f, 0f, false, false, -14.2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.82f, -0.58f)
                arcToRelative(9.61f, 9.61f, 0f, false, true, 14.71f, -1.36f)
                close()
                moveTo(14.6f, 9.36f)
                curveToRelative(0.47f, 0.47f, 0.88f, 1.04f, 1.19f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.89f, 0.46f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -9.73f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.89f, -0.46f)
                arcTo(6.45f, 6.45f, 0f, false, true, 14.6f, 9.35f)
                close()
                moveToRelative(-1.71f, 2.5f)
                curveToRelative(0.35f, 0.35f, 0.64f, 0.78f, 0.85f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, 0.4f)
                arcToRelative(3.03f, 3.03f, 0f, false, false, -5.56f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.4f)
                arcToRelative(4.03f, 4.03f, 0f, false, true, 6.54f, -1.24f)
                close()
                moveToRelative(-1.93f, 1.93f)
                arcToRelative(1.3f, 1.3f, 0f, true, true, -1.83f, 1.83f)
                arcToRelative(1.3f, 1.3f, 0f, false, true, 1.83f, -1.83f)
                close()
            }
        }.build()
        return _Wifi120!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi120: ImageVector? = null
