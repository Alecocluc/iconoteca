package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BezierCurve: ImageVector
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
                moveTo(221f, 144.4f)
                arcTo(96.26f, 96.26f, 0f, false, false, 181f, 88f)
                horizontalLineToRelative(59f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(159f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(75f)
                arcTo(96.26f, 96.26f, 0f, false, false, 35f, 144.4f)
                arcTo(32f, 32f, 0f, true, false, 71f, 184f)
                horizontalLineTo(185f)
                arcToRelative(32f, 32f, 0f, true, false, 36f, -39.6f)
                close()
                moveTo(40f, 192f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 40f, 192f)
                close()
                moveTo(128f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 64f)
                close()
                moveToRelative(88f, 128f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 216f, 192f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
