package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandTidal: ImageVector
    get() {
        if (_BrandTidal != null) {
            return _BrandTidal!!
        }
        _BrandTidal = ImageVector.Builder(
            name = "BrandTidal",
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
                moveTo(5.333f, 6f)
                lineToRelative(3.334f, 3.25f)
                lineToRelative(3.333f, -3.25f)
                lineToRelative(3.333f, 3.25f)
                lineToRelative(3.334f, -3.25f)
                lineToRelative(3.333f, 3.25f)
                lineToRelative(-3.333f, 3.25f)
                lineToRelative(-3.334f, -3.25f)
                lineToRelative(-3.333f, 3.25f)
                lineToRelative(3.333f, 3.25f)
                lineToRelative(-3.333f, 3.25f)
                lineToRelative(-3.333f, -3.25f)
                lineToRelative(3.333f, -3.25f)
                lineToRelative(-3.333f, -3.25f)
                lineToRelative(-3.334f, 3.25f)
                lineToRelative(-3.333f, -3.25f)
                lineToRelative(3.333f, -3.25f)
            }
        }.build()
        return _BrandTidal!!
    }

@Suppress("ObjectPropertyName")
private var _BrandTidal: ImageVector? = null
