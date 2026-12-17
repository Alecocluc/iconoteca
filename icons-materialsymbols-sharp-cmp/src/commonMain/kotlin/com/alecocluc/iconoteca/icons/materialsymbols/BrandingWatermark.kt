package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BrandingWatermark: ImageVector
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
                moveTo(405f, 686f)
                lineTo(766f, 686f)
                lineTo(766f, 428f)
                lineTo(405f, 428f)
                lineTo(405f, 686f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _BrandingWatermark!!
    }

@Suppress("ObjectPropertyName")
private var _BrandingWatermark: ImageVector? = null
