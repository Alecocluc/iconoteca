package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ZodiacLeo: ImageVector
    get() {
        if (_ZodiacLeo != null) {
            return _ZodiacLeo!!
        }
        _ZodiacLeo = ImageVector.Builder(
            name = "ZodiacLeo",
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
                moveTo(10f, 16f)
                curveToRelative(0f, -4f, -3f, -4.5f, -3f, -8f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                curveToRelative(0f, 3.466f, -3f, 6.196f, -3f, 10f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4f, 16f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
        }.build()
        return _ZodiacLeo!!
    }

@Suppress("ObjectPropertyName")
private var _ZodiacLeo: ImageVector? = null
