package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.PointerCollaboration2: ImageVector
    get() {
        if (_PointerCollaboration2 != null) {
            return _PointerCollaboration2!!
        }
        _PointerCollaboration2 = ImageVector.Builder(
            name = "PointerCollaboration2",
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
                moveTo(10.987f, 13.943f)
                lineToRelative(1.957f, 5.016f)
                curveToRelative(0.563f, 1.445f, 2.633f, 1.367f, 3.087f, -0.116f)
                lineToRelative(3.895f, -12.727f)
                curveToRelative(0.384f, -1.253f, -0.79f, -2.426f, -2.042f, -2.042f)
                lineToRelative(-12.727f, 3.895f)
                curveToRelative(-1.483f, 0.454f, -1.56f, 2.524f, -0.116f, 3.087f)
                lineToRelative(5.017f, 1.957f)
                curveToRelative(0.426f, 0.166f, 0.763f, 0.503f, 0.929f, 0.93f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 20f)
                lineToRelative(-1.064f, -3.151f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.785f, -0.785f)
                lineToRelative(-3.151f, -1.064f)
            }
        }.build()
        return _PointerCollaboration2!!
    }

@Suppress("ObjectPropertyName")
private var _PointerCollaboration2: ImageVector? = null
