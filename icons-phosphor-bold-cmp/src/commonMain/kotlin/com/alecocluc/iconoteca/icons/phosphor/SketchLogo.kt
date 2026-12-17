package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SketchLogo: ImageVector
    get() {
        if (_SketchLogo != null) {
            return _SketchLogo!!
        }
        _SketchLogo = ImageVector.Builder(
            name = "SketchLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(249f, 96.1f)
                lineToRelative(-56f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -9f, -4.1f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -9f, 4.1f)
                lineTo(7f, 96.1f)
                arcToRelative(12f, 12f, 0f, false, false, 0.26f, 16.09f)
                lineToRelative(112f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 17.54f, 0f)
                lineToRelative(112f, -120f)
                arcTo(12f, 12f, 0f, false, false, 249f, 96.1f)
                close()
                moveTo(213.55f, 92f)
                horizontalLineTo(182f)
                lineTo(152f, 52f)
                horizontalLineToRelative(26.55f)
                close()
                moveTo(71.88f, 116f)
                lineToRelative(21.19f, 53f)
                lineTo(43.61f, 116f)
                close()
                moveToRelative(86.4f, 0f)
                lineTo(128f, 191.69f)
                lineTo(97.72f, 116f)
                close()
                moveTo(104f, 92f)
                lineToRelative(24f, -32f)
                lineToRelative(24f, 32f)
                close()
                moveToRelative(80.12f, 24f)
                horizontalLineToRelative(28.27f)
                lineToRelative(-49.46f, 53f)
                close()
                moveTo(77.45f, 52f)
                horizontalLineTo(104f)
                lineTo(74f, 92f)
                horizontalLineTo(42.45f)
                close()
            }
        }.build()
        return _SketchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SketchLogo: ImageVector? = null
