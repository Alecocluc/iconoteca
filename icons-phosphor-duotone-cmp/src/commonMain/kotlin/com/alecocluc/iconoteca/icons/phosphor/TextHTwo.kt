package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextHTwo: ImageVector
    get() {
        if (_TextHTwo != null) {
            return _TextHTwo!!
        }
        _TextHTwo = ImageVector.Builder(
            name = "TextHTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 64f)
                verticalLineTo(208f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineToRelative(43.16f, -57.56f)
                arcToRelative(16f, 16f, 0f, true, false, -25.54f, -19.27f)
                arcToRelative(16.28f, 16.28f, 0f, false, false, -2.32f, 4.3f)
                arcToRelative(8f, 8f, 0f, true, true, -15.08f, -5.34f)
                arcToRelative(32f, 32f, 0f, true, true, 55.73f, 29.93f)
                lineTo(208f, 200f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 248f, 208f)
                close()
                moveTo(144f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(52f)
                horizontalLineTo(48f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(124f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(52f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 144f, 48f)
                close()
            }
        }.build()
        return _TextHTwo!!
    }

@Suppress("ObjectPropertyName")
private var _TextHTwo: ImageVector? = null
