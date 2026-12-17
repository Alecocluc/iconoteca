package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.EyeDashed: ImageVector
    get() {
        if (_EyeDashed != null) {
            return _EyeDashed!!
        }
        _EyeDashed = ImageVector.Builder(
            name = "EyeDashed",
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
                moveTo(13.054f, 18.946f)
                arcToRelative(11f, 11f, 0f, false, true, -2.11f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(13.054f, 5.054f)
                arcToRelative(11f, 11f, 0f, false, false, -2.11f, -0.001f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17.072f, 6.274f)
                arcToRelative(11f, 11f, 0f, false, true, 1.753f, 1.173f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18.825f, 16.552f)
                arcToRelative(11f, 11f, 0f, false, true, -1.753f, 1.174f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2.514f, 13.303f)
                arcToRelative(11f, 11f, 0f, false, true, -0.452f, -0.954f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -0.697f)
                arcToRelative(11f, 11f, 0f, false, true, 0.45f, -0.955f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21.485f, 10.697f)
                arcToRelative(11f, 11f, 0f, false, true, 0.453f, 0.955f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 0.697f)
                arcToRelative(11f, 11f, 0f, false, true, -0.453f, 0.954f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5.173f, 7.448f)
                arcToRelative(11f, 11f, 0f, false, true, 1.753f, -1.174f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6.926f, 17.726f)
                arcToRelative(11f, 11f, 0f, false, true, -1.753f, -1.174f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
        }.build()
        return _EyeDashed!!
    }

@Suppress("ObjectPropertyName")
private var _EyeDashed: ImageVector? = null
