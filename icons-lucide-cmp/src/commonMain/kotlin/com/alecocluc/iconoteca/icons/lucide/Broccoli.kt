package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Broccoli: ImageVector
    get() {
        if (_Broccoli != null) {
            return _Broccoli!!
        }
        _Broccoli = ImageVector.Builder(
            name = "Broccoli",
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
                moveTo(10f, 13f)
                arcToRelative(3f, 3f, 0f, false, true, -2.121f, -5.121f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15.606f, 14.204f)
                curveToRelative(-3.5f, 1.5f, -5.899f, 4.503f, -8.899f, 7.503f)
                arcTo(1f, 1f, 0f, false, true, 6f, 22f)
                curveToRelative(-2f, 0f, -4f, -2f, -4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.293f, -0.707f)
                curveToRelative(1.911f, -1.911f, 3.823f, -3.578f, 5.347f, -5.441f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16.573f, 14.737f)
                arcTo(4f, 4f, 0f, false, true, 14f, 11f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7.14f, 10.907f)
                arcToRelative(4f, 4f, 0f, true, true, 2.756f, -7.43f)
                arcTo(4f, 4f, 0f, false, true, 16.7f, 4.48f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 2.82f)
                arcToRelative(4f, 4f, 0f, false, true, 1.002f, 6.805f)
                arcTo(4f, 4f, 0f, true, true, 13f, 16f)
            }
        }.build()
        return _Broccoli!!
    }

@Suppress("ObjectPropertyName")
private var _Broccoli: ImageVector? = null
