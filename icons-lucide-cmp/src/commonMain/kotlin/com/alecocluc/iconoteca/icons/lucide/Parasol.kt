package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Parasol: ImageVector
    get() {
        if (_Parasol != null) {
            return _Parasol!!
        }
        _Parasol = ImageVector.Builder(
            name = "Parasol",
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
                moveTo(12.5f, 11.134f)
                lineTo(18.196f, 21f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20.425f, 5.299f)
                arcToRelative(10f, 10f, 0f, false, false, -16.941f, 9.78f)
                curveToRelative(0.183f, 0.563f, 0.843f, 0.774f, 1.355f, 0.478f)
                lineTo(20.16f, 6.711f)
                curveToRelative(0.512f, -0.296f, 0.66f, -0.973f, 0.264f, -1.413f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 21f)
                horizontalLineTo(3f)
            }
        }.build()
        return _Parasol!!
    }

@Suppress("ObjectPropertyName")
private var _Parasol: ImageVector? = null
