package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.MapShield: ImageVector
    get() {
        if (_MapShield != null) {
            return _MapShield!!
        }
        _MapShield = ImageVector.Builder(
            name = "MapShield",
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
                moveTo(15f, 11f)
                arcToRelative(3f, 3f, 0f, true, false, -3f, 3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12.249f, 21.47f)
                arcToRelative(2f, 2f, 0f, false, true, -1.662f, -0.57f)
                lineToRelative(-4.244f, -4.243f)
                arcToRelative(8f, 8f, 0f, true, true, 13.655f, -5.828f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(22f, 16f)
                curveToRelative(0f, 4f, -2.5f, 6f, -3.5f, 6f)
                reflectiveCurveToRelative(-3.5f, -2f, -3.5f, -6f)
                curveToRelative(1f, 0f, 2.5f, -0.5f, 3.5f, -1.5f)
                curveToRelative(1f, 1f, 2.5f, 1.5f, 3.5f, 1.5f)
            }
        }.build()
        return _MapShield!!
    }

@Suppress("ObjectPropertyName")
private var _MapShield: ImageVector? = null
