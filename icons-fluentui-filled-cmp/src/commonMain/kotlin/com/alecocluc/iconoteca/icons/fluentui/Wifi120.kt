package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi120: ImageVector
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
                moveTo(16.73f, 7.56f)
                curveToRelative(0.4f, 0.4f, 0.78f, 0.87f, 1.11f, 1.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.23f, 0.85f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, -13.14f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.23f, -0.86f)
                arcToRelative(9.47f, 9.47f, 0f, false, true, 14.5f, -1.34f)
                close()
                moveToRelative(-2.14f, 1.9f)
                curveToRelative(0.47f, 0.46f, 0.88f, 1.04f, 1.2f, 1.64f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, 0.69f)
                arcToRelative(4.94f, 4.94f, 0f, false, false, -8.82f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.34f, -0.67f)
                arcToRelative(6.44f, 6.44f, 0f, false, true, 10.3f, -1.64f)
                close()
                moveToRelative(-1.64f, 2.38f)
                curveToRelative(0.37f, 0.36f, 0.67f, 0.8f, 0.87f, 1.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, 0.6f)
                arcToRelative(2.63f, 2.63f, 0f, false, false, -4.82f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, -0.6f)
                arcToRelative(4.13f, 4.13f, 0f, false, true, 6.7f, -1.27f)
                close()
                moveToRelative(-2.03f, 2.04f)
                arcToRelative(1.24f, 1.24f, 0f, true, true, -1.76f, 1.76f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 1.76f, -1.76f)
                close()
            }
        }.build()
        return _Wifi120!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi120: ImageVector? = null
