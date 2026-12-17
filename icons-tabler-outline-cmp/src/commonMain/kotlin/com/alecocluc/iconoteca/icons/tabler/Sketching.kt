package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Sketching: ImageVector
    get() {
        if (_Sketching != null) {
            return _Sketching!!
        }
        _Sketching = ImageVector.Builder(
            name = "Sketching",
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
                moveTo(4f, 15f)
                curveToRelative(2f, -4.97f, 7.356f, -11f, 9f, -11f)
                curveToRelative(4.25f, 0f, -5.5f, 11.958f, -3f, 13f)
                reflectiveCurveToRelative(5.65f, -6.678f, 7.4f, -5.902f)
                curveToRelative(1.75f, 0.777f, -1.05f, 7.589f, -0.3f, 8.63f)
                reflectiveCurveToRelative(3.15f, -0.897f, 3.9f, -2.728f)
            }
        }.build()
        return _Sketching!!
    }

@Suppress("ObjectPropertyName")
private var _Sketching: ImageVector? = null
