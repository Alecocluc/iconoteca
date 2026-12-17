package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BezierCurve: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 80f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 80f)
                close()
                moveTo(40f, 152f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 40f, 152f)
                close()
                moveToRelative(176f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 216f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.07f, 144.41f)
                arcTo(96.68f, 96.68f, 0f, false, false, 181f, 88f)
                horizontalLineToRelative(59f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(159f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(75f)
                arcToRelative(96.68f, 96.68f, 0f, false, false, -40.07f, 56.41f)
                arcTo(32f, 32f, 0f, true, false, 51.08f, 146f)
                arcTo(80.6f, 80.6f, 0f, false, true, 99f, 93.44f)
                arcToRelative(32f, 32f, 0f, false, false, 58.06f, 0f)
                arcTo(80.6f, 80.6f, 0f, false, true, 204.92f, 146f)
                arcToRelative(32f, 32f, 0f, true, false, 16.15f, -1.57f)
                close()
                moveTo(56f, 176f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 56f, 176f)
                close()
                moveToRelative(72f, -80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 96f)
                close()
                moveToRelative(88f, 96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 216f, 192f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
