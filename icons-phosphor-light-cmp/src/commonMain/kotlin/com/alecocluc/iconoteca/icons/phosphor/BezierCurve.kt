package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BezierCurve: ImageVector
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
                moveTo(219.44f, 146.2f)
                arcTo(94.66f, 94.66f, 0f, false, false, 173.92f, 86f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(157.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(82.08f)
                arcToRelative(94.66f, 94.66f, 0f, false, false, -45.52f, 60.2f)
                arcToRelative(30f, 30f, 0f, true, false, 12.09f, 1.08f)
                arcToRelative(82.53f, 82.53f, 0f, false, true, 51.4f, -56.39f)
                arcToRelative(30f, 30f, 0f, false, false, 55.9f, 0f)
                arcToRelative(82.53f, 82.53f, 0f, false, true, 51.4f, 56.39f)
                arcToRelative(30f, 30f, 0f, true, false, 12.09f, -1.08f)
                close()
                moveTo(58f, 176f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 58f, 176f)
                close()
                moveToRelative(70f, -78f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 98f)
                close()
                moveToRelative(88f, 96f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 216f, 194f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
