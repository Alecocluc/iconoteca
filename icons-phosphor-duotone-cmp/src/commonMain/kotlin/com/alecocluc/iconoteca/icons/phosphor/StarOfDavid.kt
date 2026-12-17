package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StarOfDavid: ImageVector
    get() {
        if (_StarOfDavid != null) {
            return _StarOfDavid!!
        }
        _StarOfDavid = ImageVector.Builder(
            name = "StarOfDavid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 128f)
                lineToRelative(32f, 56f)
                horizontalLineTo(160f)
                lineToRelative(-32f, 56f)
                lineTo(96f, 184f)
                horizontalLineTo(32f)
                lineToRelative(32f, -56f)
                lineTo(32f, 72f)
                horizontalLineTo(96f)
                lineToRelative(32f, -56f)
                lineToRelative(32f, 56f)
                horizontalLineToRelative(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.21f, 128f)
                lineTo(231f, 76f)
                arcTo(8f, 8f, 0f, false, false, 224f, 64f)
                horizontalLineTo(164.65f)
                lineTo(135f, 12f)
                arcToRelative(8f, 8f, 0f, false, false, -13.9f, 0f)
                lineTo(91.33f, 64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -6.95f, 12f)
                lineToRelative(29.72f, 52f)
                lineTo(25.05f, 180f)
                arcToRelative(8f, 8f, 0f, false, false, 7f, 12f)
                horizontalLineTo(91.33f)
                lineToRelative(29.72f, 52f)
                arcToRelative(8f, 8f, 0f, false, false, 13.9f, 0f)
                lineToRelative(29.7f, -52f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, false, 231f, 180f)
                close()
                moveToRelative(9f, -48f)
                lineTo(192f, 111.88f)
                lineTo(173.79f, 80f)
                close()
                moveToRelative(-27.42f, 48f)
                lineToRelative(-27.42f, 48f)
                lineToRelative(-54.75f, 0f)
                lineTo(73.2f, 128f)
                lineToRelative(27.42f, -48f)
                lineToRelative(54.75f, 0f)
                close()
                moveTo(128f, 32.12f)
                lineTo(146.22f, 64f)
                horizontalLineTo(109.77f)
                close()
                moveTo(45.78f, 80f)
                horizontalLineTo(82.19f)
                lineTo(64f, 111.88f)
                close()
                moveToRelative(0f, 95.92f)
                lineTo(64f, 144.12f)
                lineTo(82.19f, 176f)
                close()
                moveTo(128f, 223.88f)
                lineTo(109.77f, 192f)
                horizontalLineToRelative(36.45f)
                close()
                moveTo(173.79f, 176f)
                lineTo(192f, 144.12f)
                lineTo(210.21f, 176f)
                close()
            }
        }.build()
        return _StarOfDavid!!
    }

@Suppress("ObjectPropertyName")
private var _StarOfDavid: ImageVector? = null
