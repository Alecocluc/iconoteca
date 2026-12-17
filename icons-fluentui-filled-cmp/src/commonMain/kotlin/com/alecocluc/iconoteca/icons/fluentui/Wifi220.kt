package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi220: ImageVector
    get() {
        if (_Wifi220 != null) {
            return _Wifi220!!
        }
        _Wifi220 = ImageVector.Builder(
            name = "Wifi220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.59f, 9.45f)
                curveToRelative(0.47f, 0.47f, 0.88f, 1.05f, 1.2f, 1.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.34f, 0.69f)
                arcToRelative(4.94f, 4.94f, 0f, false, false, -8.82f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, -0.67f)
                arcToRelative(6.44f, 6.44f, 0f, false, true, 10.3f, -1.64f)
                close()
                moveToRelative(-1.64f, 2.4f)
                curveToRelative(0.37f, 0.35f, 0.67f, 0.8f, 0.87f, 1.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, 0.6f)
                arcToRelative(2.63f, 2.63f, 0f, false, false, -4.82f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, -0.6f)
                arcToRelative(4.13f, 4.13f, 0f, false, true, 6.7f, -1.27f)
                close()
                moveToRelative(-2.03f, 2.03f)
                arcToRelative(1.24f, 1.24f, 0f, true, true, -1.76f, 1.76f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 1.76f, -1.76f)
                close()
            }
        }.build()
        return _Wifi220!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi220: ImageVector? = null
