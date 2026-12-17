package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandAudible: ImageVector
    get() {
        if (_BrandAudible != null) {
            return _BrandAudible!!
        }
        _BrandAudible = ImageVector.Builder(
            name = "BrandAudible",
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
                moveTo(18.46f, 9.75f)
                arcToRelative(9f, 9f, 0f, false, false, -12.92f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(14.34f, 11.58f)
                arcToRelative(5f, 5f, 0f, false, false, -4.68f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(22f, 13f)
                lineToRelative(-10f, 4f)
                lineToRelative(-10f, -4f)
            }
        }.build()
        return _BrandAudible!!
    }

@Suppress("ObjectPropertyName")
private var _BrandAudible: ImageVector? = null
