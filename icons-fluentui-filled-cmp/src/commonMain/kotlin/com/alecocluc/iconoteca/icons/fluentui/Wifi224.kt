package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi224: ImageVector
    get() {
        if (_Wifi224 != null) {
            return _Wifi224!!
        }
        _Wifi224 = ImageVector.Builder(
            name = "Wifi224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.96f, 16.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                close()
                moveToRelative(-2.6f, -2.74f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, 8.5f, 1.62f)
                arcToRelative(1f, 1f, 0f, true, true, -1.83f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, -5.93f, -0.01f)
                arcToRelative(1f, 1f, 0f, true, true, -1.83f, -0.8f)
                curveToRelative(0.26f, -0.6f, 0.63f, -1.15f, 1.09f, -1.61f)
                close()
                moveToRelative(-2.05f, -3f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 13f, 2.1f)
                arcToRelative(1f, 1f, 0f, true, true, -1.78f, 0.9f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -10.94f, -0.02f)
                arcToRelative(1f, 1f, 0f, true, true, -1.78f, -0.9f)
                curveToRelative(0.38f, -0.76f, 0.88f, -1.46f, 1.5f, -2.07f)
                close()
            }
        }.build()
        return _Wifi224!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi224: ImageVector? = null
