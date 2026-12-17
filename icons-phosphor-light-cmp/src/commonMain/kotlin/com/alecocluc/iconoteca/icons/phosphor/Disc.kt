package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Disc: ImageVector
    get() {
        if (_Disc != null) {
            return _Disc!!
        }
        _Disc = ImageVector.Builder(
            name = "Disc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(37.52f, 96f)
                arcToRelative(37.79f, 37.79f, 0f, false, false, -6.76f, -16.27f)
                lineToRelative(37f, -36.95f)
                arcTo(89.61f, 89.61f, 0f, false, true, 217.8f, 122f)
                close()
                moveTo(154f, 128f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 154f, 128f)
                close()
                moveToRelative(-26f, 90f)
                arcTo(90f, 90f, 0f, true, true, 187.22f, 60.29f)
                lineTo(150.27f, 97.24f)
                arcTo(38f, 38f, 0f, true, false, 165.52f, 134f)
                horizontalLineTo(217.8f)
                arcTo(90.12f, 90.12f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _Disc!!
    }

@Suppress("ObjectPropertyName")
private var _Disc: ImageVector? = null
