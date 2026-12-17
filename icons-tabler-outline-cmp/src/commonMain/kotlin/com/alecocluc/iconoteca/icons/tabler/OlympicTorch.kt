package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.OlympicTorch: ImageVector
    get() {
        if (_OlympicTorch != null) {
            return _OlympicTorch!!
        }
        _OlympicTorch = ImageVector.Builder(
            name = "OlympicTorch",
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
                moveTo(14f, 21f)
                horizontalLineToRelative(-4f)
                curveToRelative(0f, -4.364f, -1f, -7f, -2f, -11f)
                quadToRelative(4f, 2f, 8f, 0f)
                curveToRelative(-1f, 4f, -2f, 6.636f, -2f, 11f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11f, 2f)
                curveToRelative(0f, 2.5f, -1f, 2.66f, -1f, 4f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 2f, 2f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, 2f, -2f)
                curveToRelative(0f, -1.41f, -1f, -3f, -3f, -4f)
            }
        }.build()
        return _OlympicTorch!!
    }

@Suppress("ObjectPropertyName")
private var _OlympicTorch: ImageVector? = null
