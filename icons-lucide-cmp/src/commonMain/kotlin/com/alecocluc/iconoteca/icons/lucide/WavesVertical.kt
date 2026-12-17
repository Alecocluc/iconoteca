package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.WavesVertical: ImageVector
    get() {
        if (_WavesVertical != null) {
            return _WavesVertical!!
        }
        _WavesVertical = ImageVector.Builder(
            name = "WavesVertical",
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
                moveTo(12f, 2f)
                quadToRelative(2f, 2.5f, 0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 2f)
                quadToRelative(2f, 2.5f, 0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5f, 2f)
                quadToRelative(2f, 2.5f, 0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
                reflectiveQuadToRelative(0f, 5f)
            }
        }.build()
        return _WavesVertical!!
    }

@Suppress("ObjectPropertyName")
private var _WavesVertical: ImageVector? = null
