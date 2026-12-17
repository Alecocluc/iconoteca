package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Alarm: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 176f)
                arcToRelative(76f, 76f, 0f, true, true, 76f, -76f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 204f)
                close()
                moveTo(32.49f, 64.49f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
                moveToRelative(208f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(32f, 32f)
                arcTo(12f, 12f, 0f, false, true, 240.49f, 64.49f)
                close()
                moveTo(176f, 116f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(36f)
                close()
            }
        }.build()
        return _Alarm!!
    }

@Suppress("ObjectPropertyName")
private var _Alarm: ImageVector? = null
