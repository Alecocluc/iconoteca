package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Pointer2: ImageVector
    get() {
        if (_Pointer2 != null) {
            return _Pointer2!!
        }
        _Pointer2 = ImageVector.Builder(
            name = "Pointer2",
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
                moveTo(14.185f, 13.14f)
                lineToRelative(5.644f, -2.202f)
                curveToRelative(1.625f, -0.634f, 1.538f, -2.962f, -0.13f, -3.473f)
                lineToRelative(-14.319f, -4.382f)
                curveToRelative(-1.41f, -0.431f, -2.73f, 0.888f, -2.298f, 2.298f)
                lineToRelative(4.382f, 14.318f)
                curveToRelative(0.51f, 1.668f, 2.84f, 1.755f, 3.473f, 0.13f)
                lineToRelative(2.202f, -5.644f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, 1.045f, -1.045f)
            }
        }.build()
        return _Pointer2!!
    }

@Suppress("ObjectPropertyName")
private var _Pointer2: ImageVector? = null
