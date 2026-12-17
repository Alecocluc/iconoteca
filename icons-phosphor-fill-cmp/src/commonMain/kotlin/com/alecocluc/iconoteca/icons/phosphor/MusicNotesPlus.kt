package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MusicNotesPlus: ImageVector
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
                moveTo(232f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(208f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(64f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 232f, 56f)
                close()
                moveToRelative(-24f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(22.08f)
                arcTo(36f, 36f, 0f, true, false, 216f, 172f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 208f, 112f)
                close()
                moveToRelative(-54.42f, -10.67f)
                arcToRelative(8f, 8f, 0f, false, false, 2.76f, -9.88f)
                arcToRelative(8.11f, 8.11f, 0f, false, false, -1.1f, -1.79f)
                arcToRelative(55.78f, 55.78f, 0f, false, true, -11f, -39f)
                arcTo(8f, 8f, 0f, false, false, 137f, 42f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, -2.61f, 0.21f)
                lineTo(78.06f, 56.24f)
                arcTo(8f, 8f, 0f, false, false, 72f, 64f)
                verticalLineTo(174.08f)
                arcTo(36f, 36f, 0f, true, false, 88f, 204f)
                verticalLineTo(118.25f)
                lineToRelative(62.82f, -15.71f)
                arcTo(8.06f, 8.06f, 0f, false, false, 153.58f, 101.33f)
                close()
            }
        }.build()
        return _MusicNotesPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesPlus: ImageVector? = null
