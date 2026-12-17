package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Foodsteps: ImageVector
    get() {
        if (_Foodsteps != null) {
            return _Foodsteps!!
        }
        _Foodsteps = ImageVector.Builder(
            name = "Foodsteps",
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
                moveTo(4f, 16.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, 1.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 18.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, 1.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(8.52f, 12f)
                horizontalLineToRelative(-4.04f)
                curveToRelative(-0.348f, 0f, -0.678f, -0.179f, -0.823f, -0.496f)
                curveToRelative(-1.326f, -2.904f, -0.774f, -8.504f, 2.843f, -8.504f)
                reflectiveCurveToRelative(4.17f, 5.6f, 2.843f, 8.504f)
                curveToRelative(-0.145f, 0.317f, -0.475f, 0.496f, -0.824f, 0.496f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19.52f, 14f)
                horizontalLineToRelative(-4.04f)
                curveToRelative(-0.348f, 0f, -0.678f, -0.179f, -0.823f, -0.496f)
                curveToRelative(-1.326f, -2.904f, -0.774f, -8.504f, 2.843f, -8.504f)
                reflectiveCurveToRelative(4.17f, 5.6f, 2.843f, 8.504f)
                curveToRelative(-0.145f, 0.317f, -0.475f, 0.496f, -0.824f, 0.496f)
            }
        }.build()
        return _Foodsteps!!
    }

@Suppress("ObjectPropertyName")
private var _Foodsteps: ImageVector? = null
