package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi320: ImageVector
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
                moveTo(12.95f, 11.84f)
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
        return _Wifi320!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi320: ImageVector? = null
