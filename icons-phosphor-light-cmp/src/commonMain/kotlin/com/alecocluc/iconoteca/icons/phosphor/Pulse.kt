package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pulse: ImageVector
    get() {
        if (_Pulse != null) {
            return _Pulse!!
        }
        _Pulse = ImageVector.Builder(
            name = "Pulse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(203.71f)
                lineToRelative(-38.34f, 76.68f)
                arcTo(6f, 6f, 0f, false, true, 160f, 214f)
                horizontalLineToRelative(-0.3f)
                arcToRelative(6f, 6f, 0f, false, true, -5.31f, -3.85f)
                lineTo(95.51f, 55.57f)
                lineTo(61.46f, 130.48f)
                arcTo(6f, 6f, 0f, false, true, 56f, 134f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(52.14f)
                lineToRelative(38.4f, -84.48f)
                arcToRelative(6f, 6f, 0f, false, true, 11.07f, 0.34f)
                lineTo(160.74f, 193.1f)
                lineToRelative(33.89f, -67.78f)
                arcTo(6f, 6f, 0f, false, true, 200f, 122f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 238f, 128f)
                close()
            }
        }.build()
        return _Pulse!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse: ImageVector? = null
