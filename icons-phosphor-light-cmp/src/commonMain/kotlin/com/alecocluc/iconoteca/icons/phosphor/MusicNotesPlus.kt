package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MusicNotesPlus: ImageVector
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
                moveTo(230f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(206f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(62f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(50f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 230f, 56f)
                close()
                moveTo(86f, 116.68f)
                verticalLineTo(204f)
                arcToRelative(34.06f, 34.06f, 0f, true, true, -12f, -25.89f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 4.54f, -5.82f)
                lineToRelative(56f, -14f)
                arcToRelative(6f, 6f, 0f, true, true, 2.92f, 11.64f)
                lineTo(86f, 68.68f)
                verticalLineToRelative(35.64f)
                lineToRelative(72.54f, -18.14f)
                arcToRelative(6f, 6f, 0f, true, true, 2.92f, 11.64f)
                close()
                moveTo(74f, 204f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, 22f)
                arcTo(22f, 22f, 0f, false, false, 74f, 204f)
                close()
                moveToRelative(140f, -84f)
                verticalLineToRelative(52f)
                arcToRelative(34.06f, 34.06f, 0f, true, true, -12f, -25.89f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-12f, 52f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, 22f)
                arcTo(22f, 22f, 0f, false, false, 202f, 172f)
                close()
            }
        }.build()
        return _MusicNotesPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesPlus: ImageVector? = null
