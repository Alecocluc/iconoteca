package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ZodiacOphiuchus: ImageVector
    get() {
        if (_ZodiacOphiuchus != null) {
            return _ZodiacOphiuchus!!
        }
        _ZodiacOphiuchus = ImageVector.Builder(
            name = "ZodiacOphiuchus",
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
                moveTo(3f, 10f)
                arcTo(6.06f, 6.06f, 0f, false, true, 12f, 10f)
                arcTo(6.06f, 6.06f, 0f, false, false, 21f, 10f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 3f)
                verticalLineToRelative(12f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(3f)
            }
        }.build()
        return _ZodiacOphiuchus!!
    }

@Suppress("ObjectPropertyName")
private var _ZodiacOphiuchus: ImageVector? = null
