package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Ellipse: ImageVector
    get() {
        if (_Ellipse != null) {
            return _Ellipse!!
        }
        _Ellipse = ImageVector.Builder(
            name = "Ellipse",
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
                moveTo(2f, 12f)
                arcToRelative(10f, 6f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 6f, 0f, true, false, -20f, 0f)
                close()
            }
        }.build()
        return _Ellipse!!
    }

@Suppress("ObjectPropertyName")
private var _Ellipse: ImageVector? = null
