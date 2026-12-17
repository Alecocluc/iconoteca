package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ModeNight: ImageVector
    get() {
        if (_ModeNight != null) {
            return _ModeNight!!
        }
        _ModeNight = ImageVector.Builder(
            name = "ModeNight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.93f, 2.3f)
                curveToRelative(-2.04f, -0.5f, -4.02f, -0.35f, -5.77f, 0.28f)
                curveToRelative(-0.72f, 0.26f, -0.91f, 1.22f, -0.31f, 1.71f)
                arcTo(9.94f, 9.94f, 0f, false, true, 9.5f, 12f)
                arcToRelative(9.94f, 9.94f, 0f, false, true, -3.65f, 7.71f)
                curveToRelative(-0.59f, 0.49f, -0.42f, 1.45f, 0.31f, 1.7f)
                curveToRelative(1.04f, 0.38f, 2.17f, 0.59f, 3.34f, 0.59f)
                curveToRelative(6.05f, 0f, 10.85f, -5.38f, 9.87f, -11.6f)
                curveToRelative(-0.61f, -3.92f, -3.59f, -7.16f, -7.44f, -8.1f)
                close()
            }
        }.build()
        return _ModeNight!!
    }

@Suppress("ObjectPropertyName")
private var _ModeNight: ImageVector? = null
