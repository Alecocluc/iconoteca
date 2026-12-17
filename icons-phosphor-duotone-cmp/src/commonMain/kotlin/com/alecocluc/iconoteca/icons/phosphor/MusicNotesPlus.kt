package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MusicNotesPlus: ImageVector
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
                moveTo(88f, 118.25f)
                verticalLineTo(204f)
                arcToRelative(36f, 36f, 0f, true, true, -16f, -29.92f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 6.06f, -7.76f)
                lineToRelative(56f, -14f)
                arcToRelative(8f, 8f, 0f, false, true, 3.88f, 15.52f)
                lineTo(88f, 70.25f)
                verticalLineToRelative(31.5f)
                lineToRelative(70.06f, -17.51f)
                arcToRelative(8f, 8f, 0f, false, true, 3.88f, 15.52f)
                close()
                moveTo(72f, 204f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 72f, 204f)
                close()
                moveToRelative(144f, -84f)
                verticalLineToRelative(52f)
                arcToRelative(36f, 36f, 0f, true, true, -16f, -29.92f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-16f, 52f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 200f, 172f)
                close()
            }
        }.build()
        return _MusicNotesPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesPlus: ImageVector? = null
