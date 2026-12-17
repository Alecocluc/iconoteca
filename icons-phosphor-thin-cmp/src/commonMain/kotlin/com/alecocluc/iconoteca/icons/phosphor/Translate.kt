package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Translate: ImageVector
    get() {
        if (_Translate != null) {
            return _Translate!!
        }
        _Translate = ImageVector.Builder(
            name = "Translate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.58f, 214.21f)
                lineToRelative(-56f, -112f)
                arcToRelative(4f, 4f, 0f, false, false, -7.16f, 0f)
                lineTo(149.55f, 148f)
                arcTo(92.05f, 92.05f, 0f, false, true, 94f, 127.36f)
                arcTo(99.68f, 99.68f, 0f, false, false, 123.91f, 60f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(92f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(91.91f)
                arcTo(91.8f, 91.8f, 0f, false, true, 88f, 122.05f)
                arcTo(92f, 92f, 0f, false, true, 65.23f, 86.67f)
                arcToRelative(4f, 4f, 0f, true, false, -7.54f, 2.66f)
                arcToRelative(99.59f, 99.59f, 0f, false, false, 24.3f, 38f)
                arcTo(91.59f, 91.59f, 0f, false, true, 24f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(99.54f, 99.54f, 0f, false, false, 64f, -23.21f)
                arcToRelative(100.09f, 100.09f, 0f, false, false, 57.66f, 23f)
                lineToRelative(-29.22f, 58.43f)
                arcToRelative(4f, 4f, 0f, false, false, 7.16f, 3.58f)
                lineTo(138.47f, 188f)
                horizontalLineToRelative(75.06f)
                lineToRelative(14.89f, 29.79f)
                arcTo(4f, 4f, 0f, false, false, 232f, 220f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.79f, -0.42f)
                arcTo(4f, 4f, 0f, false, false, 235.58f, 214.21f)
                close()
                moveTo(142.47f, 180f)
                lineTo(176f, 112.94f)
                lineTo(209.53f, 180f)
                close()
            }
        }.build()
        return _Translate!!
    }

@Suppress("ObjectPropertyName")
private var _Translate: ImageVector? = null
