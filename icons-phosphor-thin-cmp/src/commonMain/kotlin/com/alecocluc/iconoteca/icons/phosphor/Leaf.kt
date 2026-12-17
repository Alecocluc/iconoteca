package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Leaf: ImageVector
    get() {
        if (_Leaf != null) {
            return _Leaf!!
        }
        _Leaf = ImageVector.Builder(
            name = "Leaf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.45f, 40.31f)
                arcToRelative(4f, 4f, 0f, false, false, -3.76f, -3.76f)
                curveTo(141.06f, 32.16f, 81.46f, 54.39f, 56.24f, 96f)
                curveTo(39f, 124.56f, 39.9f, 158.37f, 58.8f, 191.54f)
                lineTo(37.17f, 213.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(21.63f, -21.64f)
                curveToRelative(17.39f, 9.91f, 35f, 14.89f, 51.83f, 14.89f)
                arcTo(83.43f, 83.43f, 0f, false, false, 160f, 199.76f)
                curveTo(201.61f, 174.54f, 223.84f, 114.93f, 219.45f, 40.31f)
                close()
                moveTo(155.82f, 192.92f)
                curveToRelative(-25.37f, 15.37f, -55.56f, 14.75f, -85.48f, -1.61f)
                lineToRelative(92.5f, -92.49f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineToRelative(-92.49f, 92.5f)
                curveToRelative(-16.36f, -29.92f, -17f, -60.11f, -1.61f, -85.48f)
                curveTo(86.34f, 61.77f, 141.72f, 41f, 211.66f, 44.34f)
                curveTo(215f, 114.28f, 194.23f, 169.66f, 155.82f, 192.92f)
                close()
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
