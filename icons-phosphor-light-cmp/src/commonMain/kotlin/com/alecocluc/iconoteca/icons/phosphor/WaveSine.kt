package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WaveSine: ImageVector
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
                moveTo(237.43f, 130.55f)
                curveTo(215.84f, 176.57f, 197f, 198f, 178f, 198f)
                curveToRelative(-23.83f, 0f, -39.2f, -32.76f, -55.47f, -67.45f)
                curveTo(109.26f, 102.17f, 94.17f, 70f, 78f, 70f)
                curveToRelative(-9.18f, 0f, -25f, 10.5f, -48.53f, 60.55f)
                arcToRelative(6f, 6f, 0f, false, true, -10.86f, -5.1f)
                curveTo(40.16f, 79.43f, 59f, 58f, 78f, 58f)
                curveToRelative(23.83f, 0f, 39.2f, 32.76f, 55.47f, 67.45f)
                curveTo(146.74f, 153.83f, 161.83f, 186f, 178f, 186f)
                curveToRelative(9.18f, 0f, 25.05f, -10.5f, 48.53f, -60.55f)
                arcToRelative(6f, 6f, 0f, false, true, 10.86f, 5.1f)
                close()
            }
        }.build()
        return _WaveSine!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSine: ImageVector? = null
