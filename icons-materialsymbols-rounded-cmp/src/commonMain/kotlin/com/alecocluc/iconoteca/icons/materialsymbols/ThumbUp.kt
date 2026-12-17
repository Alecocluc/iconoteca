package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ThumbUp: ImageVector
    get() {
        if (_ThumbUp != null) {
            return _ThumbUp!!
        }
        _ThumbUp = ImageVector.Builder(
            name = "ThumbUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(855f, 328f)
                quadTo(879f, 328f, 897f, 346f)
                quadTo(915f, 364f, 915f, 388f)
                lineTo(915f, 469.84f)
                quadTo(915f, 477f, 916.5f, 484.5f)
                quadTo(918f, 492f, 915f, 499f)
                lineTo(789f, 789f)
                quadTo(780.12f, 810.25f, 759.41f, 825.12f)
                quadTo(738.69f, 840f, 716f, 840f)
                lineTo(272f, 840f)
                lineTo(272f, 328f)
                lineTo(497f, 90f)
                quadTo(510.6f, 76f, 529.19f, 73.5f)
                quadTo(547.77f, 71f, 565f, 81f)
                quadTo(582f, 91f, 590.5f, 108.5f)
                quadTo(599f, 126f, 594.7f, 145f)
                lineTo(556f, 328f)
                lineTo(855f, 328f)
                close()
                moveTo(332f, 353f)
                lineTo(332f, 780f)
                lineTo(729f, 780f)
                lineTo(855f, 481f)
                lineTo(855f, 388f)
                lineTo(482f, 388f)
                lineTo(535f, 139f)
                lineTo(332f, 353f)
                close()
                moveTo(139f, 840f)
                quadTo(114.25f, 840f, 96.63f, 822.37f)
                quadTo(79f, 804.75f, 79f, 780f)
                lineTo(79f, 388f)
                quadTo(79f, 363.25f, 96.63f, 345.62f)
                quadTo(114.25f, 328f, 139f, 328f)
                lineTo(272f, 328f)
                lineTo(272f, 388f)
                lineTo(139f, 388f)
                lineTo(139f, 780f)
                lineTo(272f, 780f)
                lineTo(272f, 840f)
                lineTo(139f, 840f)
                close()
                moveTo(332f, 780f)
                lineTo(332f, 353f)
                lineTo(332f, 780f)
                close()
            }
        }.build()
        return _ThumbUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUp: ImageVector? = null
