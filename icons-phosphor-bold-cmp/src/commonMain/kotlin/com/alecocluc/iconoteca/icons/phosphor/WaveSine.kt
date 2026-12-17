package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WaveSine: ImageVector
    get() {
        if (_WaveSine != null) {
            return _WaveSine!!
        }
        _WaveSine = ImageVector.Builder(
            name = "WaveSine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.86f, 133.1f)
                curveToRelative(-23f, 49f, -43f, 70.9f, -64.82f, 70.9f)
                curveToRelative(-27.64f, 0f, -43.8f, -34.44f, -60.9f, -70.9f)
                curveTo(110f, 117.78f, 102.53f, 102f, 94.92f, 90.73f)
                curveTo(88.39f, 81.09f, 82.53f, 76f, 78f, 76f)
                curveToRelative(-3.82f, 0f, -18.24f, 4.12f, -43.09f, 57.1f)
                arcToRelative(12f, 12f, 0f, false, true, -21.73f, -10.2f)
                curveToRelative(23f, -49f, 43f, -70.9f, 64.82f, -70.9f)
                curveToRelative(27.64f, 0f, 43.8f, 34.44f, 60.9f, 70.9f)
                curveToRelative(7.19f, 15.32f, 14.61f, 31.15f, 22.22f, 42.37f)
                curveToRelative(6.53f, 9.64f, 12.39f, 14.73f, 17f, 14.73f)
                curveToRelative(3.82f, 0f, 18.24f, -4.12f, 43.09f, -57.1f)
                arcToRelative(12f, 12f, 0f, false, true, 21.73f, 10.2f)
                close()
            }
        }.build()
        return _WaveSine!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSine: ImageVector? = null
