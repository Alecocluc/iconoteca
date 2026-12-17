package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MusicNotesPlus: ImageVector
    get() {
        if (_MusicNotesPlus != null) {
            return _MusicNotesPlus!!
        }
        _MusicNotesPlus = ImageVector.Builder(
            name = "MusicNotesPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(212f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 236f, 56f)
                close()
                moveToRelative(-16f, 68f)
                verticalLineToRelative(48f)
                arcToRelative(40f, 40f, 0f, true, true, -24f, -36.65f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-24f, 48f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 196f, 172f)
                close()
                moveTo(92f, 121.37f)
                verticalLineTo(204f)
                arcToRelative(40f, 40f, 0f, true, true, -24f, -36.65f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 9.09f, -11.64f)
                lineToRelative(52f, -13f)
                arcToRelative(12f, 12f, 0f, false, true, 5.82f, 23.28f)
                lineTo(92f, 73.37f)
                verticalLineTo(96.63f)
                lineToRelative(53.09f, -13.27f)
                arcToRelative(12f, 12f, 0f, false, true, 5.82f, 23.28f)
                close()
                moveTo(68f, 204f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 68f, 204f)
                close()
            }
        }.build()
        return _MusicNotesPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesPlus: ImageVector? = null
