package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandInfakt: ImageVector
    get() {
        if (_BrandInfakt != null) {
            return _BrandInfakt!!
        }
        _BrandInfakt = ImageVector.Builder(
            name = "BrandInfakt",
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
                moveTo(14.936f, 6.063f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5.52f, 5f)
                curveToRelative(0.002f, -0.033f, -1.69f, 1.568f, 1.02f, 3.733f)
                curveToRelative(-1.092f, 2.015f, 0.853f, 2.992f, 0.853f, 2.992f)
                curveToRelative(-0.972f, 1.879f, 1.39f, 2.805f, 1.39f, 2.805f)
                curveToRelative(-1f, 2.39f, -2f, 4.68f, -3.555f, 6.454f)
                curveToRelative(1.495f, 0.09f, 2.04f, -0.196f, 2.9f, -0.844f)
                curveToRelative(3.386f, -2.552f, 4.937f, -6.471f, 5.765f, -8.62f)
                curveToRelative(0.385f, -1.001f, -0.323f, -2.47f, -1.247f, -2.964f)
                curveToRelative(-2.52f, -1.35f, -7.178f, -3.526f, -7.127f, -3.555f)
            }
        }.build()
        return _BrandInfakt!!
    }

@Suppress("ObjectPropertyName")
private var _BrandInfakt: ImageVector? = null
