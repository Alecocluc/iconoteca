package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 256f)
                curveToRelative(0f, 0.9f, 0f, 1.8f, 0f, 2.7f)
                curveToRelative(-0.4f, 36.5f, -33.6f, 61.3f, -70.1f, 61.3f)
                lineTo(344f, 320f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                curveToRelative(0f, 3.4f, 0.4f, 6.7f, 1f, 9.9f)
                curveToRelative(2.1f, 10.2f, 6.5f, 20f, 10.8f, 29.9f)
                curveToRelative(6.1f, 13.8f, 12.1f, 27.5f, 12.1f, 42f)
                curveToRelative(0f, 31.8f, -21.6f, 60.7f, -53.4f, 62f)
                curveToRelative(-3.5f, 0.1f, -7f, 0.2f, -10.6f, 0.2f)
                curveToRelative(-141.4f, 0f, -256f, -114.6f, -256f, -256f)
                reflectiveCurveTo(114.6f, 0f, 256f, 0f)
                reflectiveCurveTo(512f, 114.6f, 512f, 256f)
                close()
                moveTo(128f, 288f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(288f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(96f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
