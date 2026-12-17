package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EjectSimple: ImageVector
    get() {
        if (_EjectSimple != null) {
            return _EjectSimple!!
        }
        _EjectSimple = ImageVector.Builder(
            name = "EjectSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 208f)
                close()
                moveTo(29.2f, 157.12f)
                arcToRelative(12f, 12f, 0f, false, true, 1.51f, -12.83f)
                lineTo(112.37f, 43.46f)
                arcToRelative(20.1f, 20.1f, 0f, false, true, 31.26f, 0f)
                lineToRelative(81.66f, 100.83f)
                arcTo(12.1f, 12.1f, 0f, false, true, 215.92f, 164f)
                horizontalLineTo(40.08f)
                arcTo(12f, 12f, 0f, false, true, 29.2f, 157.12f)
                close()
                moveToRelative(7.22f, -3.44f)
                arcTo(4f, 4f, 0f, false, false, 40.08f, 156f)
                horizontalLineTo(215.92f)
                arcToRelative(4f, 4f, 0f, false, false, 3.66f, -2.32f)
                arcToRelative(4f, 4f, 0f, false, false, -0.51f, -4.36f)
                lineTo(137.41f, 48.5f)
                arcToRelative(12.09f, 12.09f, 0f, false, false, -18.82f, 0f)
                lineTo(36.93f, 149.32f)
                arcTo(4f, 4f, 0f, false, false, 36.42f, 153.68f)
                close()
            }
        }.build()
        return _EjectSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EjectSimple: ImageVector? = null
