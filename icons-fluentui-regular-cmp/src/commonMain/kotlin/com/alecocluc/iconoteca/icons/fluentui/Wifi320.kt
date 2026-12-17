package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wifi320: ImageVector
    get() {
        if (_Wifi320 != null) {
            return _Wifi320!!
        }
        _Wifi320 = ImageVector.Builder(
            name = "Wifi320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.89f, 11.85f)
                curveToRelative(0.35f, 0.36f, 0.64f, 0.8f, 0.85f, 1.26f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, 0.4f)
                arcToRelative(3.03f, 3.03f, 0f, false, false, -5.56f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.4f)
                arcToRelative(4.03f, 4.03f, 0f, false, true, 6.54f, -1.24f)
                close()
                moveToRelative(-1.93f, 1.94f)
                arcToRelative(1.3f, 1.3f, 0f, true, true, -1.83f, 1.83f)
                arcToRelative(1.3f, 1.3f, 0f, false, true, 1.83f, -1.83f)
                close()
            }
        }.build()
        return _Wifi320!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi320: ImageVector? = null
