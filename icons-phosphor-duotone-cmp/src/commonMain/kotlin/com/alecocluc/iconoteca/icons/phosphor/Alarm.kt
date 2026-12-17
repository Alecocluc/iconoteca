package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Alarm: ImageVector
    get() {
        if (_Alarm != null) {
            return _Alarm!!
        }
        _Alarm = ImageVector.Builder(
            name = "Alarm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 128f)
                arcToRelative(88f, 88f, 0f, true, true, -88f, -88f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96.11f, 96.11f, 0f, false, false, 128f, 32f)
                close()
                moveToRelative(0f, 176f)
                arcToRelative(80f, 80f, 0f, true, true, 80f, -80f)
                arcTo(80.09f, 80.09f, 0f, false, true, 128f, 208f)
                close()
                moveTo(61.66f, 29.66f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 18.34f, 50.34f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, true, true, 61.66f, 29.66f)
                close()
                moveToRelative(176f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 237.66f, 61.66f)
                close()
                moveTo(184f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _Alarm!!
    }

@Suppress("ObjectPropertyName")
private var _Alarm: ImageVector? = null
