package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SpeakerSimpleSlash: ImageVector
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
                moveTo(188f, 152f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(36f, -68f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 224f, 84f)
                close()
                moveTo(211f, 213.31f)
                arcToRelative(4f, 4f, 0f, true, true, -5.92f, 5.38f)
                lineToRelative(-49f, -53.94f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -2.24f, 3.59f)
                arcTo(3.92f, 3.92f, 0f, false, true, 152f, 228f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -2.46f, -0.84f)
                lineTo(78.63f, 172f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 32f, 84f)
                horizontalLineTo(82.59f)
                lineTo(45f, 42.69f)
                arcTo(4f, 4f, 0f, false, true, 51f, 37.31f)
                close()
                moveTo(148f, 156f)
                lineTo(89.87f, 92f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, 2.46f, 0.84f)
                lineToRelative(65.54f, 51f)
                close()
                moveToRelative(-33.39f, -89.8f)
                lineToRelative(33.39f, -26f)
                verticalLineToRelative(66.65f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -6.46f, -3.16f)
                lineToRelative(-39.85f, 31f)
                arcToRelative(4f, 4f, 0f, true, false, 4.92f, 6.31f)
                close()
            }
        }.build()
        return _SpeakerSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleSlash: ImageVector? = null
