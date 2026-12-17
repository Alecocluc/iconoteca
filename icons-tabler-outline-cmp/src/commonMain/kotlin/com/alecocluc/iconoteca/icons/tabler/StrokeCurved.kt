package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.StrokeCurved: ImageVector
    get() {
        if (_StrokeCurved != null) {
            return _StrokeCurved!!
        }
        _StrokeCurved = ImageVector.Builder(
            name = "StrokeCurved",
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
                moveTo(4f, 19f)
                horizontalLineToRelative(1.341f)
                arcToRelative(7f, 7f, 0f, false, false, 6.845f, -5.533f)
                lineToRelative(0.628f, -2.934f)
                arcToRelative(7f, 7f, 0f, false, true, 6.846f, -5.533f)
                horizontalLineToRelative(1.34f)
            }
        }.build()
        return _StrokeCurved!!
    }

@Suppress("ObjectPropertyName")
private var _StrokeCurved: ImageVector? = null
