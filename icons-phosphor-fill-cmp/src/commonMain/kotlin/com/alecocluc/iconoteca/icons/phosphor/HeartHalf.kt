package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HeartHalf: ImageVector
    get() {
        if (_HeartHalf != null) {
            return _HeartHalf!!
        }
        _HeartHalf = ImageVector.Builder(
            name = "HeartHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 32f)
                curveToRelative(-20.65f, 0f, -38.73f, 8.88f, -50f, 23.89f)
                curveTo(116.73f, 40.88f, 98.65f, 32f, 78f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 70f, 103.79f, 126.67f, 108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, 0f)
                curveTo(136.21f, 220.67f, 240f, 164f, 240f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, false, 178f, 32f)
                close()
                moveTo(128f, 206.8f)
                verticalLineTo(96f)
                arcToRelative(48f, 48f, 0f, false, true, 41.61f, -47.56f)
                arcTo(83.85f, 83.85f, 0f, false, true, 178f, 48f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                curveTo(224f, 147.61f, 146.25f, 196.15f, 128f, 206.8f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
