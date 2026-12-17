package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wifi420: ImageVector
    get() {
        if (_Wifi420 != null) {
            return _Wifi420!!
        }
        _Wifi420 = ImageVector.Builder(
            name = "Wifi420",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.92f, 13.88f)
                arcToRelative(1.24f, 1.24f, 0f, true, true, -1.76f, 1.76f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 1.76f, -1.76f)
                close()
            }
        }.build()
        return _Wifi420!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi420: ImageVector? = null
