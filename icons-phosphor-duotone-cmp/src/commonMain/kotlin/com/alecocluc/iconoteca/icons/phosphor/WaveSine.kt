package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WaveSine: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 128f)
                curveToRelative(-52f, 110.85f, -78f, 55.43f, -104f, 0f)
                close()
                moveTo(24f, 128f)
                horizontalLineTo(128f)
                curveTo(102f, 72.57f, 76f, 17.15f, 24f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.24f, 131.4f)
                curveToRelative(-22f, 46.8f, -41.4f, 68.6f, -61.2f, 68.6f)
                curveToRelative(-25.1f, 0f, -40.73f, -33.32f, -57.28f, -68.6f)
                curveTo(107.7f, 103.56f, 92.9f, 72f, 78f, 72f)
                curveToRelative(-16.4f, 0f, -36.31f, 37.21f, -46.72f, 59.4f)
                arcToRelative(8f, 8f, 0f, false, true, -14.48f, -6.8f)
                curveTo(38.71f, 77.8f, 58.16f, 56f, 78f, 56f)
                curveToRelative(25.1f, 0f, 40.73f, 33.32f, 57.28f, 68.6f)
                curveTo(148.3f, 152.44f, 163.1f, 184f, 178f, 184f)
                curveToRelative(16.4f, 0f, 36.31f, -37.21f, 46.72f, -59.4f)
                arcToRelative(8f, 8f, 0f, false, true, 14.48f, 6.8f)
                close()
            }
        }.build()
        return _WaveSine!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSine: ImageVector? = null
