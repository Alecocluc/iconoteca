package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BezierCurve: ImageVector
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
                moveTo(217.83f, 148.07f)
                arcTo(92.6f, 92.6f, 0f, false, false, 165.53f, 84f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(155.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(90.47f)
                arcToRelative(92.6f, 92.6f, 0f, false, false, -52.3f, 64.07f)
                arcToRelative(28f, 28f, 0f, true, false, 8.07f, 0.64f)
                arcToRelative(84.51f, 84.51f, 0f, false, true, 55f, -60.36f)
                arcToRelative(28f, 28f, 0f, false, false, 53.46f, 0f)
                arcToRelative(84.53f, 84.53f, 0f, false, true, 55f, 60.36f)
                arcToRelative(28f, 28f, 0f, true, false, 8.07f, -0.64f)
                close()
                moveTo(60f, 176f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 60f, 176f)
                close()
                moveToRelative(68f, -76f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 100f)
                close()
                moveToRelative(88f, 96f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 216f, 196f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
