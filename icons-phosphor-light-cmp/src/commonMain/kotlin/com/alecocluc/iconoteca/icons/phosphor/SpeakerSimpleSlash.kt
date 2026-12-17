package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerSimpleSlash: ImageVector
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
                moveTo(186f, 152f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(38f, -70f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 224f, 82f)
                close()
                moveTo(212.44f, 212f)
                arcToRelative(6f, 6f, 0f, false, true, -8.88f, 8.08f)
                lineTo(158f, 169.92f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, -9.68f, 4.74f)
                lineTo(77.94f, 174f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, true, 32f, 82f)
                horizontalLineTo(78.07f)
                lineTo(43.56f, 44f)
                arcTo(6f, 6f, 0f, false, true, 52.44f, 36f)
                close()
                moveTo(146f, 156.72f)
                lineTo(89f, 94f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 3.68f, 1.26f)
                lineTo(146f, 211.73f)
                close()
                moveToRelative(-30.17f, -89f)
                lineTo(146f, 44.27f)
                verticalLineToRelative(62.56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -9.68f, -4.74f)
                lineToRelative(-39.85f, 31f)
                arcToRelative(6f, 6f, 0f, true, false, 7.36f, 9.47f)
                close()
            }
        }.build()
        return _SpeakerSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleSlash: ImageVector? = null
