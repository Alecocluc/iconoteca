package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CoatHanger: ImageVector
    get() {
        if (_CoatHanger != null) {
            return _CoatHanger!!
        }
        _CoatHanger = ImageVector.Builder(
            name = "CoatHanger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.18f, 174.4f)
                lineTo(134.67f, 96f)
                lineToRelative(27.72f, -20.8f)
                arcTo(4f, 4f, 0f, false, false, 164f, 72f)
                arcToRelative(36f, 36f, 0f, true, false, -72f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 55.92f, -2f)
                lineToRelative(-30.26f, 22.7f)
                lineToRelative(-0.14f, 0.1f)
                lineTo(16.82f, 174.4f)
                arcTo(12f, 12f, 0f, false, false, 24f, 196f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 7.2f, -21.6f)
                close()
                moveToRelative(-3.41f, 10.87f)
                arcTo(3.88f, 3.88f, 0f, false, true, 232f, 188f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -7.2f)
                lineTo(128f, 101f)
                lineToRelative(106.38f, 79.8f)
                arcTo(3.88f, 3.88f, 0f, false, true, 235.77f, 185.27f)
                close()
            }
        }.build()
        return _CoatHanger!!
    }

@Suppress("ObjectPropertyName")
private var _CoatHanger: ImageVector? = null
