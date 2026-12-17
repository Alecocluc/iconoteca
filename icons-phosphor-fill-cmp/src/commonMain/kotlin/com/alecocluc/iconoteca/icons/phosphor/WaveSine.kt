package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WaveSine: ImageVector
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(-4.78f, 91.44f)
                curveToRelative(-16.68f, 35f, -31.06f, 50.56f, -46.65f, 50.56f)
                curveToRelative(-19.68f, 0f, -31.39f, -24.56f, -43.79f, -50.56f)
                curveTo(112f, 113f, 101f, 90f, 91.43f, 90f)
                curveToRelative(-3.74f, 0f, -14.37f, 4f, -32.21f, 41.44f)
                arcToRelative(8f, 8f, 0f, false, true, -14.44f, -6.88f)
                curveTo(61.46f, 89.59f, 75.84f, 74f, 91.43f, 74f)
                curveToRelative(19.68f, 0f, 31.39f, 24.56f, 43.79f, 50.56f)
                curveTo(144f, 143f, 155f, 166f, 164.57f, 166f)
                curveToRelative(3.74f, 0f, 14.37f, -4f, 32.21f, -41.44f)
                arcToRelative(8f, 8f, 0f, true, true, 14.44f, 6.88f)
                close()
            }
        }.build()
        return _WaveSine!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSine: ImageVector? = null
