package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MusicNotesPlus: ImageVector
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
                moveTo(228f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(204f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 228f, 56f)
                close()
                moveTo(84f, 115.12f)
                verticalLineTo(204f)
                arcToRelative(32.06f, 32.06f, 0f, true, true, -8f, -21.13f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, -3.88f)
                lineToRelative(56f, -14f)
                arcTo(4f, 4f, 0f, false, true, 137f, 53.88f)
                lineTo(84f, 67.12f)
                verticalLineToRelative(39.76f)
                lineToRelative(75f, -18.76f)
                arcTo(4f, 4f, 0f, false, true, 161f, 95.88f)
                close()
                moveTo(76f, 204f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 76f, 204f)
                close()
                moveToRelative(136f, -84f)
                verticalLineToRelative(52f)
                arcToRelative(32.06f, 32.06f, 0f, true, true, -8f, -21.13f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-8f, 52f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 204f, 172f)
                close()
            }
        }.build()
        return _MusicNotesPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesPlus: ImageVector? = null
