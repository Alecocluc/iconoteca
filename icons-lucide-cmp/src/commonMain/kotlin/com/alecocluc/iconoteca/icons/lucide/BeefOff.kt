package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.BeefOff: ImageVector
    get() {
        if (_BeefOff != null) {
            return _BeefOff!!
        }
        _BeefOff = ImageVector.Builder(
            name = "BeefOff",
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
                moveTo(11.771f, 6.109f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.12f, 3.12f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17.852f, 12.185f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.035f, -9.04f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18.013f, 18.013f)
                curveTo(15.029f, 20.349f, 10.831f, 22f, 7f, 22f)
                arcToRelative(3f, 3f, 0f, false, true, -2.68f, -1.66f)
                lineTo(2.4f, 16.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(18.5f, 6f)
                lineToRelative(2.19f, 4.5f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.139f, 4.393f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6.355f, 6.37f)
                arcToRelative(7f, 7f, 0f, false, false, -0.075f, 0.23f)
                curveToRelative(-1.1f, 3.13f, -0.78f, 3.9f, -3.18f, 6.08f)
                arcTo(3f, 3f, 0f, false, false, 5f, 18f)
                curveToRelative(3.356f, 0f, 6.993f, -1.267f, 9.85f, -3.151f)
            }
        }.build()
        return _BeefOff!!
    }

@Suppress("ObjectPropertyName")
private var _BeefOff: ImageVector? = null
