package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wifi324: ImageVector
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
                moveTo(10.94f, 16.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                close()
                moveToRelative(-2.5f, -2.62f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 8.28f, 1.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, 0.6f)
                arcTo(3.6f, 3.6f, 0f, false, false, 8.75f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.37f, -0.6f)
                curveToRelative(0.26f, -0.59f, 0.62f, -1.12f, 1.06f, -1.57f)
                close()
            }
        }.build()
        return _Wifi324!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi324: ImageVector? = null
