package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FireSimple: ImageVector
    get() {
        if (_FireSimple != null) {
            return _FireSimple!!
        }
        _FireSimple = ImageVector.Builder(
            name = "FireSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(143.38f, 17.85f)
                arcToRelative(8f, 8f, 0f, false, false, -12.63f, 3.41f)
                lineToRelative(-22f, 60.41f)
                lineTo(84.59f, 58.26f)
                arcToRelative(8f, 8f, 0f, false, false, -11.93f, 0.89f)
                curveTo(51f, 87.53f, 40f, 116.08f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 84.55f, 165.21f, 36f, 143.38f, 17.85f)
                close()
            }
        }.build()
        return _FireSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireSimple: ImageVector? = null
