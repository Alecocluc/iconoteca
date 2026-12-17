package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ZodiacLibra: ImageVector
    get() {
        if (_ZodiacLibra != null) {
            return _ZodiacLibra!!
        }
        _ZodiacLibra = ImageVector.Builder(
            name = "ZodiacLibra",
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
                moveTo(3f, 16f)
                horizontalLineToRelative(6.857f)
                curveToRelative(0.162f, -0.012f, 0.19f, -0.323f, 0.038f, -0.38f)
                arcToRelative(6f, 6f, 0f, true, true, 4.212f, 0f)
                curveToRelative(-0.153f, 0.057f, -0.125f, 0.368f, 0.038f, 0.38f)
                horizontalLineTo(21f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 20f)
                horizontalLineToRelative(18f)
            }
        }.build()
        return _ZodiacLibra!!
    }

@Suppress("ObjectPropertyName")
private var _ZodiacLibra: ImageVector? = null
