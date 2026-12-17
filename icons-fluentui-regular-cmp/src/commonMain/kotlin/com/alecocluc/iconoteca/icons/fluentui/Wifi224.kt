package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wifi224: ImageVector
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
                moveTo(17.74f, 10.75f)
                curveToRelative(0.6f, 0.6f, 1.1f, 1.3f, 1.5f, 2.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, 0.68f)
                arcToRelative(6.56f, 6.56f, 0f, false, false, -11.71f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, -0.67f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, 12.9f, -2.06f)
                close()
                moveToRelative(-2.1f, 3.07f)
                curveToRelative(0.45f, 0.45f, 0.82f, 1f, 1.08f, 1.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, 0.6f)
                arcTo(3.6f, 3.6f, 0f, false, false, 8.75f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.37f, -0.6f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 8.26f, -1.57f)
                close()
                moveToRelative(-2.58f, 2.62f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                close()
            }
        }.build()
        return _Wifi224!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi224: ImageVector? = null
