package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MusicNotes: ImageVector
    get() {
        if (_MusicNotes != null) {
            return _MusicNotes!!
        }
        _MusicNotes = ImageVector.Builder(
            name = "MusicNotes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.46f, 28.85f)
                arcToRelative(4f, 4f, 0f, false, false, -3.43f, -0.73f)
                lineToRelative(-128f, 32f)
                arcTo(4f, 4f, 0f, false, false, 76f, 64f)
                verticalLineTo(182.87f)
                arcTo(32f, 32f, 0f, true, false, 84f, 204f)
                verticalLineTo(115.12f)
                lineToRelative(120f, -30f)
                verticalLineToRelative(65.75f)
                arcTo(32f, 32f, 0f, true, false, 212f, 172f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 210.46f, 28.85f)
                close()
                moveTo(52f, 228f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 52f, 228f)
                close()
                moveToRelative(128f, -32f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 180f, 196f)
                close()
                moveTo(84f, 106.88f)
                verticalLineTo(67.12f)
                lineToRelative(120f, -30f)
                verticalLineTo(76.88f)
                close()
            }
        }.build()
        return _MusicNotes!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotes: ImageVector? = null
