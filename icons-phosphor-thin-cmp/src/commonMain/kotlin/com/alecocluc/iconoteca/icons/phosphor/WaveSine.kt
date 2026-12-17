package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WaveSine: ImageVector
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
                moveTo(235.62f, 129.7f)
                curveTo(214.4f, 174.93f, 196.1f, 196f, 178f, 196f)
                curveToRelative(-22.56f, 0f, -37.67f, -32.21f, -53.66f, -66.3f)
                curveTo(110.15f, 99.37f, 95.44f, 68f, 78f, 68f)
                curveToRelative(-14.2f, 0f, -31.13f, 20.76f, -50.34f, 61.7f)
                arcToRelative(4f, 4f, 0f, false, true, -7.24f, -3.4f)
                curveTo(41.6f, 81.07f, 59.9f, 60f, 78f, 60f)
                curveToRelative(22.56f, 0f, 37.67f, 32.21f, 53.66f, 66.3f)
                curveTo(145.85f, 156.63f, 160.56f, 188f, 178f, 188f)
                curveToRelative(14.2f, 0f, 31.13f, -20.76f, 50.34f, -61.7f)
                arcToRelative(4f, 4f, 0f, false, true, 7.24f, 3.4f)
                close()
            }
        }.build()
        return _WaveSine!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSine: ImageVector? = null
