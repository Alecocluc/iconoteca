package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleSix: ImageVector
    get() {
        if (_NumberCircleSix != null) {
            return _NumberCircleSix!!
        }
        _NumberCircleSix = ImageVector.Builder(
            name = "NumberCircleSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(0f, -104f)
                curveToRelative(-0.61f, 0f, -1.22f, 0f, -1.82f, 0f)
                lineTo(142.87f, 84.1f)
                arcToRelative(8f, 8f, 0f, false, false, -13.74f, -8.2f)
                lineToRelative(-32.23f, 54f)
                arcTo(36f, 36f, 0f, true, false, 128f, 112f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 168f)
                close()
            }
        }.build()
        return _NumberCircleSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSix: ImageVector? = null
