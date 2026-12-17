package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RewindCircle: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(173.89f, 92.47f)
                arcToRelative(4f, 4f, 0f, false, false, -4.11f, 0.2f)
                lineToRelative(-48f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 6.66f)
                lineToRelative(48f, 32f)
                arcTo(4f, 4f, 0f, false, false, 176f, 160f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 173.89f, 92.47f)
                close()
                moveTo(168f, 152.53f)
                lineTo(131.21f, 128f)
                lineTo(168f, 103.47f)
                close()
                moveTo(117.89f, 92.47f)
                arcToRelative(4f, 4f, 0f, false, false, -4.11f, 0.2f)
                lineToRelative(-48f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 6.66f)
                lineToRelative(48f, 32f)
                arcTo(4f, 4f, 0f, false, false, 120f, 160f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 117.89f, 92.47f)
                close()
                moveTo(112f, 152.53f)
                lineTo(75.21f, 128f)
                lineTo(112f, 103.47f)
                close()
            }
        }.build()
        return _RewindCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RewindCircle: ImageVector? = null
