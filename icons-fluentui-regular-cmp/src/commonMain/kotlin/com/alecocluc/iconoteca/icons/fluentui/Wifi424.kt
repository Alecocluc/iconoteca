package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wifi424: ImageVector
    get() {
        if (_Wifi424 != null) {
            return _Wifi424!!
        }
        _Wifi424 = ImageVector.Builder(
            name = "Wifi424",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.94f, 18.56f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, -2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                close()
            }
        }.build()
        return _Wifi424!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi424: ImageVector? = null
