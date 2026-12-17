package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Equalizer: ImageVector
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
            ) {
                moveTo(78f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(72f)
                arcTo(6f, 6f, 0f, false, true, 78f, 96f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(80f, -64f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(80f, -96f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(184f, 70f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(48f, 52f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Equalizer!!
    }

@Suppress("ObjectPropertyName")
private var _Equalizer: ImageVector? = null
