package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ZodiacAquarius: ImageVector
    get() {
        if (_ZodiacAquarius != null) {
            return _ZodiacAquarius!!
        }
        _ZodiacAquarius = ImageVector.Builder(
            name = "ZodiacAquarius",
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
                moveToRelative(2f, 10f)
                lineToRelative(2.456f, -3.684f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.106f, -0.013f)
                lineToRelative(2.39f, 3.413f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.096f, -0.001f)
                lineToRelative(2.402f, -3.432f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.098f, 0f)
                lineToRelative(2.402f, 3.432f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.098f, 0f)
                lineToRelative(2.389f, -3.413f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.106f, 0.013f)
                lineTo(22f, 10f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(2f, 18.002f)
                lineToRelative(2.456f, -3.684f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.106f, -0.013f)
                lineToRelative(2.39f, 3.413f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.097f, 0f)
                lineToRelative(2.402f, -3.432f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.098f, 0f)
                lineToRelative(2.402f, 3.432f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.098f, 0f)
                lineToRelative(2.389f, -3.413f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.106f, 0.013f)
                lineTo(22f, 18.002f)
            }
        }.build()
        return _ZodiacAquarius!!
    }

@Suppress("ObjectPropertyName")
private var _ZodiacAquarius: ImageVector? = null
