package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandSublimeText: ImageVector
    get() {
        if (_BrandSublimeText != null) {
            return _BrandSublimeText!!
        }
        _BrandSublimeText = ImageVector.Builder(
            name = "BrandSublimeText",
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
                moveTo(19f, 8f)
                lineToRelative(-14f, 4.5f)
                verticalLineToRelative(-5.5f)
                lineToRelative(14f, -4.5f)
                lineToRelative(0f, 5.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 17f)
                lineToRelative(-14f, 4.5f)
                verticalLineToRelative(-5.5f)
                lineToRelative(14f, -4.5f)
                lineToRelative(0f, 5.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 11.5f)
                lineToRelative(-14f, -4.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5f, 12.5f)
                lineToRelative(14f, 4.5f)
            }
        }.build()
        return _BrandSublimeText!!
    }

@Suppress("ObjectPropertyName")
private var _BrandSublimeText: ImageVector? = null
