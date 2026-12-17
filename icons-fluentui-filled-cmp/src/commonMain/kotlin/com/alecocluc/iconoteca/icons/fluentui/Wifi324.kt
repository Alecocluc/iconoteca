package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi324: ImageVector
    get() {
        if (_Wifi324 != null) {
            return _Wifi324!!
        }
        _Wifi324 = ImageVector.Builder(
            name = "Wifi324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.94f, 16.45f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                close()
                moveToRelative(-2.6f, -2.75f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, 8.5f, 1.63f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, -5.93f, -0.01f)
                arcToRelative(1f, 1f, 0f, true, true, -1.83f, -0.8f)
                curveToRelative(0.27f, -0.6f, 0.63f, -1.16f, 1.1f, -1.62f)
                close()
            }
        }.build()
        return _Wifi324!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi324: ImageVector? = null
