package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.LeafMaple: ImageVector
    get() {
        if (_LeafMaple != null) {
            return _LeafMaple!!
        }
        _LeafMaple = ImageVector.Builder(
            name = "LeafMaple",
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
                moveTo(5f, 21f)
                curveToRelative(0.5f, -4.5f, 2.5f, -8f, 7f, -10f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(13f, 19f)
                curveToRelative(-2.733f, 0f, -4.16f, -3.11f, -5f, -5f)
                curveToRelative(-1.892f, -0.84f, -4f, -1.826f, -4f, -4.556f)
                curveToRelative(1.014f, -0.644f, 2.816f, -0.649f, 4f, -0.444f)
                curveToRelative(-0.312f, -2.071f, -0.37f, -4.414f, 1f, -6f)
                curveToRelative(2.364f, 0.369f, 3f, 4f, 3f, 4f)
                curveToRelative(1.463f, -1.368f, 4f, -2f, 6f, -2f)
                curveToRelative(0f, 2f, -0.63f, 4.538f, -2f, 6f)
                quadToRelative(3.687f, 0.996f, 4f, 3f)
                curveToRelative(-1.586f, 1.36f, -3.933f, 1.311f, -6f, 1f)
                quadToRelative(0.19f, 1.098f, -1f, 4f)
            }
        }.build()
        return _LeafMaple!!
    }

@Suppress("ObjectPropertyName")
private var _LeafMaple: ImageVector? = null
