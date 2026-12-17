package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MusicNotes: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 172f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 208f, 172f)
                close()
                moveTo(52f, 176f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 52f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.92f, 25.69f)
                arcToRelative(8f, 8f, 0f, false, false, -6.86f, -1.45f)
                lineToRelative(-128f, 32f)
                arcTo(8f, 8f, 0f, false, false, 72f, 64f)
                verticalLineTo(174.08f)
                arcTo(36f, 36f, 0f, true, false, 88f, 204f)
                verticalLineTo(118.25f)
                lineToRelative(112f, -28f)
                verticalLineToRelative(51.83f)
                arcTo(36f, 36f, 0f, true, false, 216f, 172f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 212.92f, 25.69f)
                close()
                moveTo(52f, 224f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 52f, 224f)
                close()
                moveTo(88f, 101.75f)
                verticalLineTo(70.25f)
                lineToRelative(112f, -28f)
                verticalLineToRelative(31.5f)
                close()
                moveTo(180f, 192f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 180f, 192f)
                close()
            }
        }.build()
        return _MusicNotes!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotes: ImageVector? = null
