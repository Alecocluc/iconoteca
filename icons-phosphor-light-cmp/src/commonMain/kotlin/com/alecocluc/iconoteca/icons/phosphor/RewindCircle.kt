package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RewindCircle: ImageVector
    get() {
        if (_RewindCircle != null) {
            return _RewindCircle!!
        }
        _RewindCircle = ImageVector.Builder(
            name = "RewindCircle",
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
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(174.83f, 90.71f)
                arcToRelative(6f, 6f, 0f, false, false, -6.16f, 0.3f)
                lineTo(122f, 122.12f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -9.33f, -5f)
                lineToRelative(-48f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 10f)
                lineToRelative(48f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, -5f)
                verticalLineTo(133.88f)
                lineTo(168.67f, 165f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, -5f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 174.83f, 90.71f)
                close()
                moveTo(110f, 148.79f)
                lineTo(78.82f, 128f)
                lineTo(110f, 107.21f)
                close()
                moveToRelative(56f, 0f)
                lineTo(134.82f, 128f)
                lineTo(166f, 107.21f)
                close()
            }
        }.build()
        return _RewindCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RewindCircle: ImageVector? = null
