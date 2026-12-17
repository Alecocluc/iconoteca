package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.SparkleHighlight: ImageVector
    get() {
        if (_SparkleHighlight != null) {
            return _SparkleHighlight!!
        }
        _SparkleHighlight = ImageVector.Builder(
            name = "SparkleHighlight",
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
                moveTo(14.504f, 8.522f)
                lineToRelative(-1.758f, -4.032f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, -1.492f, 0f)
                lineToRelative(-1.759f, 4.032f)
                curveToRelative(-0.19f, 0.436f, -0.537f, 0.784f, -0.973f, 0.973f)
                lineToRelative(-4.032f, 1.759f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, 0f, 1.492f)
                lineToRelative(4.033f, 1.758f)
                curveToRelative(0.436f, 0.19f, 0.784f, 0.538f, 0.973f, 0.974f)
                lineToRelative(1.759f, 4.033f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, 1.492f, 0f)
                lineToRelative(1.758f, -4.033f)
                curveToRelative(0.19f, -0.436f, 0.538f, -0.784f, 0.974f, -0.974f)
                lineToRelative(4.033f, -1.758f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, 0f, -1.492f)
                lineToRelative(-4.033f, -1.759f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -0.974f, -0.973f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 3f)
                lineToRelative(2f, 2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 3f)
                lineToRelative(-2f, 2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 21f)
                lineToRelative(2f, -2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 21f)
                lineToRelative(-2f, -2f)
            }
        }.build()
        return _SparkleHighlight!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleHighlight: ImageVector? = null
