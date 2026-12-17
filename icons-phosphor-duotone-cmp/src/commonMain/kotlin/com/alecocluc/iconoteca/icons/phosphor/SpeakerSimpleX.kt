package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SpeakerSimpleX: ImageVector
    get() {
        if (_SpeakerSimpleX != null) {
            return _SpeakerSimpleX!!
        }
        _SpeakerSimpleX = ImageVector.Builder(
            name = "SpeakerSimpleX",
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
                moveTo(155.51f, 24.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.42f, 0.88f)
                lineTo(77.25f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(8f, 8f, 0f, false, false, 160f, 224f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 155.51f, 24.81f)
                close()
                moveTo(144f, 207.64f)
                lineTo(84.91f, 161.69f)
                arcTo(7.94f, 7.94f, 0f, false, false, 80f, 160f)
                horizontalLineTo(32f)
                verticalLineTo(96f)
                horizontalLineTo(80f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, 4.91f, -1.69f)
                lineTo(144f, 48.36f)
                close()
                moveToRelative(101.66f, -61.3f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(216f, 139.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 128f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(216f, 116.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(227.31f, 128f)
                close()
            }
        }.build()
        return _SpeakerSimpleX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleX: ImageVector? = null
