package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Plunger: ImageVector
    get() {
        if (_Plunger != null) {
            return _Plunger!!
        }
        _Plunger = ImageVector.Builder(
            name = "Plunger",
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
                moveTo(12.71f, 14.12f)
                lineToRelative(7.81f, -7.82f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, -2.82f)
                lineToRelative(-7.82f, 7.81f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3.71f, 13.22f)
                lineToRelative(0.7f, -0.71f)
                arcToRelative(5f, 5f, 0f, false, true, 7.08f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 7.08f)
                lineToRelative(-0.71f, 0.7f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 12.5f)
                lineToRelative(8.5f, 8.5f)
            }
        }.build()
        return _Plunger!!
    }

@Suppress("ObjectPropertyName")
private var _Plunger: ImageVector? = null
