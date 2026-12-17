package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.HulaHoop: ImageVector
    get() {
        if (_HulaHoop != null) {
            return _HulaHoop!!
        }
        _HulaHoop = ImageVector.Builder(
            name = "HulaHoop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4f, 6f)
                lineToRelative(2f, 1.5f)
                lineToRelative(6f, 0.5f)
                lineToRelative(6f, -0.5f)
                lineToRelative(2f, -1.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16f, 21f)
                lineToRelative(-4f, -8f)
                verticalLineToRelative(-5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(8f, 21f)
                lineToRelative(4f, -8f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9.007f, 10.999f)
                curveToRelative(-2.37f, 0.32f, -4.007f, 1.201f, -4.007f, 2.001f)
                curveToRelative(0f, 1.105f, 3.134f, 2f, 7f, 2f)
                reflectiveCurveToRelative(7f, -0.895f, 7f, -2f)
                curveToRelative(0f, -0.798f, -1.636f, -1.679f, -4f, -2f)
            }
        }.build()
        return _HulaHoop!!
    }

@Suppress("ObjectPropertyName")
private var _HulaHoop: ImageVector? = null
