package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BrandingWatermark: ImageVector
    get() {
        if (_BrandingWatermark != null) {
            return _BrandingWatermark!!
        }
        _BrandingWatermark = ImageVector.Builder(
            name = "BrandingWatermark",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 686f)
                lineTo(736f, 686f)
                quadTo(749f, 686f, 757.5f, 677.5f)
                quadTo(766f, 669f, 766f, 656f)
                lineTo(766f, 458f)
                quadTo(766f, 445f, 757.5f, 436.5f)
                quadTo(749f, 428f, 736f, 428f)
                lineTo(435f, 428f)
                quadTo(422f, 428f, 413.5f, 436.5f)
                quadTo(405f, 445f, 405f, 458f)
                lineTo(405f, 656f)
                quadTo(405f, 669f, 413.5f, 677.5f)
                quadTo(422f, 686f, 435f, 686f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _BrandingWatermark!!
    }

@Suppress("ObjectPropertyName")
private var _BrandingWatermark: ImageVector? = null
