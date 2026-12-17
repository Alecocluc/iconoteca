package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Mesh: ImageVector
    get() {
        if (_Mesh != null) {
            return _Mesh!!
        }
        _Mesh = ImageVector.Builder(
            name = "Mesh",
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
                moveTo(3f, 9f)
                horizontalLineToRelative(18f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 15f)
                horizontalLineToRelative(18f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(8f, 4f)
                curveToRelative(0.485f, 0.445f, 3.5f, 3.312f, 3.5f, 8f)
                curveToRelative(0f, 0.663f, -0.07f, 4.848f, -3.5f, 8f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 4f)
                arcToRelative(17f, 17f, 0f, false, true, 2.004f, 8f)
                curveToRelative(0f, 1.51f, -0.201f, 4.628f, -2.004f, 8f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18.778f, 20f)
                horizontalLineToRelative(-13.556f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, -2.222f, -2.222f)
                verticalLineToRelative(-11.556f)
                curveToRelative(0f, -1.227f, 0.995f, -2.222f, 2.222f, -2.222f)
                horizontalLineToRelative(13.556f)
                curveToRelative(1.227f, 0f, 2.222f, 0.995f, 2.222f, 2.222f)
                verticalLineToRelative(11.556f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, -2.222f, 2.222f)
            }
        }.build()
        return _Mesh!!
    }

@Suppress("ObjectPropertyName")
private var _Mesh: ImageVector? = null
