package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Infinity2: ImageVector
    get() {
        if (_Infinity2 != null) {
            return _Infinity2!!
        }
        _Infinity2 = ImageVector.Builder(
            name = "Infinity2",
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
                moveTo(13.94f, 9.39f)
                arcToRelative(10f, 10f, 0f, false, true, 0.232f, -0.218f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 5.656f)
                arcToRelative(10f, 10f, 0f, false, true, -2.172f, -2.828f)
                arcToRelative(10f, 10f, 0f, false, false, -2.172f, -2.828f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 5.656f)
                arcToRelative(10f, 10f, 0f, false, false, 0.234f, -0.219f)
            }
        }.build()
        return _Infinity2!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity2: ImageVector? = null
