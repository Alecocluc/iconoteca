package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SpeakerSimpleSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 32f)
                verticalLineTo(224f)
                lineTo(80f, 168f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                close()
            }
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
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineTo(160f, 175.09f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -12.91f, 6.31f)
                lineTo(77.25f, 176f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 32f, 80f)
                horizontalLineTo(73.55f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveTo(144f, 157.49f)
                lineTo(88.1f, 96f)
                horizontalLineTo(32f)
                verticalLineToRelative(64f)
                horizontalLineTo(80f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 4.91f, 1.69f)
                lineTo(144f, 207.64f)
                close()
                moveTo(117.06f, 69.31f)
                lineToRelative(26.94f, -21f)
                verticalLineToRelative(58.47f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -12.91f, -6.31f)
                lineToRelative(-39.85f, 31f)
                arcToRelative(8f, 8f, 0f, false, false, 9.82f, 12.63f)
                close()
            }
        }.build()
        return _SpeakerSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleSlash: ImageVector? = null
