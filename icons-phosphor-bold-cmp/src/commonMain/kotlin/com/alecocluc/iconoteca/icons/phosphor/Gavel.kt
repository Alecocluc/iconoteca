package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.14f, 113.86f)
                lineToRelative(-16f, -16f)
                arcToRelative(20f, 20f, 0f, false, false, -23.06f, -3.75f)
                lineToRelative(-45.2f, -45.2f)
                arcToRelative(20f, 20f, 0f, false, false, -3.74f, -23.06f)
                lineToRelative(-16f, -16f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineToRelative(16f, 16f)
                arcToRelative(20f, 20f, 0f, false, false, 23f, 3.79f)
                lineTo(29.36f, 181.38f)
                arcToRelative(32f, 32f, 0f, false, false, 45.26f, 45.26f)
                lineTo(134f, 167.21f)
                arcToRelative(20f, 20f, 0f, false, false, 3.81f, 22.94f)
                lineToRelative(16f, 16f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineToRelative(64f, -64f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.29f)
                close()
                moveTo(80f, 98.34f)
                lineTo(69.64f, 88f)
                lineTo(128f, 29.65f)
                lineTo(138.34f, 40f)
                close()
                moveTo(57.64f, 209.67f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.32f)
                lineToRelative(59.52f, -59.52f)
                lineToRelative(11.31f, 11.32f)
                close()
                moveToRelative(92.7f, -60.29f)
                lineToRelative(-43.72f, -43.72f)
                lineToRelative(39f, -39f)
                lineToRelative(43.72f, 43.72f)
                close()
                moveToRelative(17.65f, 37f)
                lineTo(157.65f, 176f)
                lineTo(216f, 117.66f)
                lineTo(226.34f, 128f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
