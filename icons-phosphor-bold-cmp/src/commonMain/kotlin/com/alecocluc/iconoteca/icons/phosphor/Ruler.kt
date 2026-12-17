package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Ruler: ImageVector
    get() {
        if (_Ruler != null) {
            return _Ruler!!
        }
        _Ruler = ImageVector.Builder(
            name = "Ruler",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.15f, 70.54f)
                lineTo(185.46f, 17.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.29f, 0f)
                lineTo(17.85f, 157.17f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.29f)
                lineToRelative(52.69f, 52.68f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineTo(238.15f, 98.83f)
                arcTo(20f, 20f, 0f, false, false, 238.15f, 70.54f)
                close()
                moveTo(84.68f, 218.34f)
                lineToRelative(-47f, -47f)
                lineTo(64f, 145f)
                lineToRelative(23.52f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(81f, 128f)
                lineToRelative(15f, -15f)
                lineToRelative(23.51f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(113f, 96f)
                lineToRelative(15f, -15f)
                lineToRelative(23.52f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(145f, 64f)
                lineToRelative(26.35f, -26.34f)
                lineToRelative(47f, 47f)
                close()
            }
        }.build()
        return _Ruler!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler: ImageVector? = null
