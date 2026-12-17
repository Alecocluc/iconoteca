package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Wifi24: ImageVector
    get() {
        if (_Wifi24 != null) {
            return _Wifi24!!
        }
        _Wifi24 = ImageVector.Builder(
            name = "Wifi24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(12f, 17.3f), radius = 12.4917f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.78f, 10.7f)
                curveToRelative(0.6f, 0.6f, 1.12f, 1.33f, 1.5f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.77f, 0.9f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -10.94f, -0.02f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, -0.9f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 13f, -2.07f)
                close()
                moveToRelative(-2.04f, 3f)
                curveToRelative(0.46f, 0.46f, 0.83f, 1.02f, 1.1f, 1.62f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, -5.93f, -0.01f)
                arcToRelative(1f, 1f, 0f, true, true, -1.83f, -0.8f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, 8.49f, -1.61f)
                close()
                moveToRelative(4.68f, -5.4f)
                curveToRelative(0.5f, 0.5f, 0.99f, 1.09f, 1.4f, 1.69f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 1.14f)
                arcToRelative(9.92f, 9.92f, 0f, false, false, -16.36f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, -1.15f)
                arcTo(11.92f, 11.92f, 0f, false, true, 20.42f, 8.3f)
                close()
                moveToRelative(-7.36f, 8.14f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                close()
            }
        }.build()
        return _Wifi24!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi24: ImageVector? = null
