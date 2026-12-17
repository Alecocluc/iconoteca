package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EjectSimple: ImageVector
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
                moveTo(230f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
                moveTo(27.39f, 158f)
                arcTo(14f, 14f, 0f, false, true, 29.16f, 143f)
                lineTo(110.82f, 42.2f)
                arcToRelative(22.1f, 22.1f, 0f, false, true, 34.36f, 0f)
                lineTo(226.84f, 143f)
                arcToRelative(14.09f, 14.09f, 0f, false, true, -10.93f, 23f)
                horizontalLineTo(40.09f)
                arcTo(14f, 14f, 0f, false, true, 27.39f, 158f)
                close()
                moveToRelative(10.83f, -5.16f)
                arcTo(2f, 2f, 0f, false, false, 40.09f, 154f)
                horizontalLineTo(215.91f)
                arcToRelative(2f, 2f, 0f, false, false, 1.87f, -1.18f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -2.24f)
                lineTo(135.86f, 49.76f)
                arcToRelative(10.1f, 10.1f, 0f, false, false, -15.72f, 0f)
                lineTo(38.49f, 150.58f)
                arcTo(2f, 2f, 0f, false, false, 38.22f, 152.82f)
                close()
            }
        }.build()
        return _EjectSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EjectSimple: ImageVector? = null
