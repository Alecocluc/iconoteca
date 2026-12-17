package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SteeringWheel: ImageVector
    get() {
        if (_SteeringWheel != null) {
            return _SteeringWheel!!
        }
        _SteeringWheel = ImageVector.Builder(
            name = "SteeringWheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(222.4f, 145.55f)
                arcTo(96.6f, 96.6f, 0f, false, true, 218.54f, 160f)
                horizontalLineToRelative(-53f)
                arcToRelative(8f, 8f, 0f, false, false, -7.5f, 5.19f)
                lineToRelative(-21.9f, 58.47f)
                curveToRelative(-2.69f, 0.22f, -5.41f, 0.34f, -8.15f, 0.34f)
                reflectiveCurveToRelative(-5.5f, -0.12f, -8.2f, -0.35f)
                lineTo(97.94f, 165.2f)
                arcToRelative(8f, 8f, 0f, false, false, -7.49f, -5.2f)
                horizontalLineToRelative(-53f)
                arcToRelative(96.6f, 96.6f, 0f, false, true, -3.86f, -14.45f)
                arcToRelative(128f, 128f, 0f, false, true, 188.8f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 152f)
                close()
                moveToRelative(104f, -24f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveTo(40f, 128f)
                verticalLineToRelative(0.33f)
                arcToRelative(135.93f, 135.93f, 0f, false, true, 176f, 0f)
                verticalLineTo(128f)
                arcToRelative(88f, 88f, 0f, false, false, -176f, 0f)
                close()
                moveToRelative(67.5f, 85.58f)
                lineTo(90.45f, 168f)
                horizontalLineTo(49.63f)
                arcTo(88.35f, 88.35f, 0f, false, false, 107.5f, 213.58f)
                close()
                moveTo(128f, 216f)
                curveToRelative(0.83f, 0f, 1.66f, 0f, 2.49f, 0f)
                lineToRelative(20.07f, -53.57f)
                arcToRelative(16.07f, 16.07f, 0f, false, true, 15f, -10.39f)
                horizontalLineToRelative(47.12f)
                curveToRelative(0.38f, -1.31f, 0.72f, -2.64f, 1f, -4f)
                arcToRelative(120f, 120f, 0f, false, false, -171.4f, 0f)
                curveToRelative(0.31f, 1.34f, 0.65f, 2.67f, 1f, 4f)
                horizontalLineTo(90.45f)
                arcToRelative(16.08f, 16.08f, 0f, false, true, 15f, 10.4f)
                lineToRelative(20f, 53.56f)
                curveTo(126.31f, 216f, 127.15f, 216f, 128f, 216f)
                close()
                moveToRelative(78.37f, -48f)
                horizontalLineTo(165.55f)
                lineToRelative(-17.09f, 45.59f)
                arcTo(88.34f, 88.34f, 0f, false, false, 206.37f, 168f)
                close()
            }
        }.build()
        return _SteeringWheel!!
    }

@Suppress("ObjectPropertyName")
private var _SteeringWheel: ImageVector? = null
