package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Alarm: ImageVector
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
            ) {
                moveTo(128f, 34f)
                arcToRelative(94f, 94f, 0f, true, false, 94f, 94f)
                arcTo(94.11f, 94.11f, 0f, false, false, 128f, 34f)
                close()
                moveToRelative(0f, 176f)
                arcToRelative(82f, 82f, 0f, true, true, 82f, -82f)
                arcTo(82.1f, 82.1f, 0f, false, true, 128f, 210f)
                close()
                moveTo(60.24f, 28.24f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
                moveToRelative(176f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(32f, 32f)
                arcTo(6f, 6f, 0f, false, true, 236.24f, 60.24f)
                close()
                moveTo(184f, 122f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(50f)
                close()
            }
        }.build()
        return _Alarm!!
    }

@Suppress("ObjectPropertyName")
private var _Alarm: ImageVector? = null
