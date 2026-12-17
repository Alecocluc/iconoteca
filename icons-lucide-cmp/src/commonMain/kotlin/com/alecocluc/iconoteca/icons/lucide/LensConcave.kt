package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.LensConcave: ImageVector
    get() {
        if (_LensConcave != null) {
            return _LensConcave!!
        }
        _LensConcave = ImageVector.Builder(
            name = "LensConcave",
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
                moveTo(7f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.6f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 16.8f)
                arcTo(1f, 1f, 0f, false, false, 7f, 22f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, -1.6f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, -16.8f)
                arcTo(1f, 1f, 0f, false, false, 17f, 2f)
                close()
            }
        }.build()
        return _LensConcave!!
    }

@Suppress("ObjectPropertyName")
private var _LensConcave: ImageVector? = null
