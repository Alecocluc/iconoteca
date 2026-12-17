package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ZodiacVirgo: ImageVector
    get() {
        if (_ZodiacVirgo != null) {
            return _ZodiacVirgo!!
        }
        _ZodiacVirgo = ImageVector.Builder(
            name = "ZodiacVirgo",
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
                moveTo(11f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 5f, 0f)
                verticalLineTo(16f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16f, 11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 5f, 0f)
                verticalLineTo(16f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 19f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 5f, 0f)
                verticalLineTo(19f)
            }
        }.build()
        return _ZodiacVirgo!!
    }

@Suppress("ObjectPropertyName")
private var _ZodiacVirgo: ImageVector? = null
