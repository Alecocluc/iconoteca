package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SpeakerSimpleSlash: ImageVector
    get() {
        if (_SpeakerSimpleSlash != null) {
            return _SpeakerSimpleSlash!!
        }
        _SpeakerSimpleSlash = ImageVector.Builder(
            name = "SpeakerSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 152f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(40f, -72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 224f, 80f)
                close()
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(73.55f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(8f, 8f, 0f, false, false, 160f, 224f)
                verticalLineTo(175.09f)
                lineToRelative(42.08f, 46.29f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(92.16f, 77.59f)
                arcTo(8f, 8f, 0f, false, false, 160f, 106.83f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -12.91f, -6.31f)
                lineToRelative(-39.85f, 31f)
                arcToRelative(8f, 8f, 0f, false, false, -1f, 11.7f)
                close()
            }
        }.build()
        return _SpeakerSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleSlash: ImageVector? = null
