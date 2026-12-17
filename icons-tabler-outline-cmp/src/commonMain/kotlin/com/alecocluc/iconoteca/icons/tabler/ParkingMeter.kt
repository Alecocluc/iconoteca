package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.ParkingMeter: ImageVector
    get() {
        if (_ParkingMeter != null) {
            return _ParkingMeter!!
        }
        _ParkingMeter = ImageVector.Builder(
            name = "ParkingMeter",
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
                moveTo(15f, 9f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 19f)
                verticalLineToRelative(3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10.938f, 19f)
                horizontalLineToRelative(2.122f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 3.868f, -2.82f)
                lineToRelative(1.775f, -5.68f)
                curveToRelative(1.082f, -3.463f, -0.882f, -7.138f, -4.386f, -8.208f)
                arcToRelative(6.7f, 6.7f, 0f, false, false, -1.96f, -0.292f)
                horizontalLineToRelative(-0.716f)
                curveToRelative(-3.668f, 0f, -6.641f, 2.939f, -6.641f, 6.563f)
                curveToRelative(0f, 0.657f, 0.1f, 1.31f, 0.296f, 1.937f)
                lineToRelative(1.775f, 5.68f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 3.867f, 2.82f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11f, 12f)
                horizontalLineToRelative(2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 12f)
                verticalLineToRelative(3f)
            }
        }.build()
        return _ParkingMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ParkingMeter: ImageVector? = null
