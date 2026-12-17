package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.PointerCollaboration: ImageVector
    get() {
        if (_PointerCollaboration != null) {
            return _PointerCollaboration!!
        }
        _PointerCollaboration = ImageVector.Builder(
            name = "PointerCollaboration",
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
                moveTo(13.943f, 13.013f)
                lineToRelative(5.016f, -1.957f)
                curveToRelative(1.445f, -0.563f, 1.367f, -2.633f, -0.116f, -3.087f)
                lineToRelative(-12.727f, -3.895f)
                curveToRelative(-1.253f, -0.384f, -2.426f, 0.79f, -2.042f, 2.042f)
                lineToRelative(3.895f, 12.727f)
                curveToRelative(0.454f, 1.483f, 2.524f, 1.56f, 3.087f, 0.116f)
                lineToRelative(1.957f, -5.017f)
                curveToRelative(0.166f, -0.426f, 0.503f, -0.763f, 0.93f, -0.929f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20f, 15f)
                lineToRelative(-3.151f, 1.064f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.785f, 0.785f)
                lineToRelative(-1.064f, 3.151f)
            }
        }.build()
        return _PointerCollaboration!!
    }

@Suppress("ObjectPropertyName")
private var _PointerCollaboration: ImageVector? = null
