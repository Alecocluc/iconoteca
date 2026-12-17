package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BezierCurve: ImageVector
    get() {
        if (_BezierCurve != null) {
            return _BezierCurve!!
        }
        _BezierCurve = ImageVector.Builder(
            name = "BezierCurve",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.28f, 141f)
                arcToRelative(100.61f, 100.61f, 0f, false, false, -31.4f, -49f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(161.94f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(63.12f)
                arcToRelative(100.61f, 100.61f, 0f, false, false, -31.4f, 49f)
                arcTo(36f, 36f, 0f, true, false, 56f, 143.74f)
                arcTo(76.66f, 76.66f, 0f, false, true, 97.15f, 98.53f)
                arcToRelative(36f, 36f, 0f, false, false, 61.7f, 0f)
                arcTo(76.66f, 76.66f, 0f, false, true, 200f, 143.74f)
                arcTo(36f, 36f, 0f, true, false, 224.28f, 141f)
                close()
                moveTo(40f, 188f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 40f, 188f)
                close()
                moveToRelative(88f, -96f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 92f)
                close()
                moveToRelative(88f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 216f, 188f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
