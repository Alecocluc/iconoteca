package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AddPhotoAlternate: ImageVector
    get() {
        if (_AddPhotoAlternate != null) {
            return _AddPhotoAlternate!!
        }
        _AddPhotoAlternate = ImageVector.Builder(
            name = "AddPhotoAlternate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(589f, 120f)
                quadTo(567f, 144f, 556f, 174.67f)
                quadTo(545f, 205.34f, 545f, 237f)
                quadTo(545f, 310.87f, 597.07f, 362.93f)
                quadTo(649.13f, 415f, 723f, 415f)
                quadTo(754.66f, 415f, 785.33f, 404f)
                quadTo(816f, 393f, 840f, 371f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(240f, 678f)
                lineTo(720f, 678f)
                lineTo(576f, 486f)
                lineTo(449f, 653f)
                lineTo(355f, 529f)
                lineTo(240f, 678f)
                close()
                moveTo(693f, 355f)
                lineTo(693f, 268f)
                lineTo(605f, 268f)
                lineTo(605f, 208f)
                lineTo(693f, 208f)
                lineTo(693f, 120f)
                lineTo(753f, 120f)
                lineTo(753f, 208f)
                lineTo(840f, 208f)
                lineTo(840f, 268f)
                lineTo(753f, 268f)
                lineTo(753f, 355f)
                lineTo(693f, 355f)
                close()
            }
        }.build()
        return _AddPhotoAlternate!!
    }

@Suppress("ObjectPropertyName")
private var _AddPhotoAlternate: ImageVector? = null
