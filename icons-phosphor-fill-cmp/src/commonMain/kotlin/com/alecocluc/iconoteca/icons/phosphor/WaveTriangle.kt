package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WaveTriangle: ImageVector
    get() {
        if (_WaveTriangle != null) {
            return _WaveTriangle!!
        }
        _WaveTriangle = ImageVector.Builder(
            name = "WaveTriangle",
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
                moveToRelative(-9.85f, 93.12f)
                lineToRelative(-40f, 48f)
                arcTo(8f, 8f, 0f, false, true, 160f, 184f)
                horizontalLineToRelative(-0.43f)
                arcToRelative(8f, 8f, 0f, false, true, -6.23f, -3.55f)
                lineToRelative(-58f, -87.09f)
                lineTo(62.15f, 133.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, -10.24f)
                lineToRelative(40f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 12.81f, 0.68f)
                lineToRelative(58.05f, 87.09f)
                lineToRelative(33.14f, -39.77f)
                arcToRelative(8f, 8f, 0f, true, true, 12.3f, 10.24f)
                close()
            }
        }.build()
        return _WaveTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _WaveTriangle: ImageVector? = null
