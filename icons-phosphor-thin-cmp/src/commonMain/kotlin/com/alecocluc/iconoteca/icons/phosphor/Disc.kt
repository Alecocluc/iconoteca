package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Disc: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(35.77f, 96f)
                arcToRelative(35.78f, 35.78f, 0f, false, false, -7.66f, -18.45f)
                lineToRelative(39.68f, -39.68f)
                arcTo(91.64f, 91.64f, 0f, false, true, 219.91f, 124f)
                close()
                moveTo(156f, 128f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 156f, 128f)
                close()
                moveToRelative(-28f, 92f)
                arcTo(92f, 92f, 0f, true, true, 190.13f, 60.21f)
                lineTo(150.45f, 99.89f)
                arcTo(36f, 36f, 0f, true, false, 163.77f, 132f)
                horizontalLineToRelative(56.14f)
                arcTo(92.11f, 92.11f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _Disc!!
    }

@Suppress("ObjectPropertyName")
private var _Disc: ImageVector? = null
