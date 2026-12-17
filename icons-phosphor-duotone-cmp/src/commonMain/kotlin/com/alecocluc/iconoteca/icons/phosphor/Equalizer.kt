package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Equalizer: ImageVector
    get() {
        if (_Equalizer != null) {
            return _Equalizer!!
        }
        _Equalizer = ImageVector.Builder(
            name = "Equalizer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(24f, 128f)
                horizontalLineTo(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(24f)
                close()
                moveToRelative(80f, 64f)
                horizontalLineToRelative(48f)
                verticalLineTo(160f)
                horizontalLineTo(104f)
                close()
                moveToRelative(80f, -96f)
                verticalLineToRelative(96f)
                horizontalLineToRelative(48f)
                verticalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 80f, 96f)
                close()
                moveToRelative(72f, 24f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(32f, -48f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(80f, 128f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 80f, 128f)
                close()
                moveToRelative(-16f, 8f)
                horizontalLineTo(32f)
                verticalLineToRelative(48f)
                horizontalLineTo(64f)
                close()
                moveToRelative(96f, 24f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 160f, 160f)
                close()
                moveToRelative(-16f, 8f)
                horizontalLineTo(112f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(96f, -72f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 240f, 96f)
                close()
                moveToRelative(-16f, 8f)
                horizontalLineTo(192f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _Equalizer!!
    }

@Suppress("ObjectPropertyName")
private var _Equalizer: ImageVector? = null
