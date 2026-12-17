package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NearMe: ImageVector
    get() {
        if (_NearMe != null) {
            return _NearMe!!
        }
        _NearMe = ImageVector.Builder(
            name = "NearMe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(413f, 547f)
                lineTo(137f, 440f)
                quadTo(127f, 436f, 122.5f, 428f)
                quadTo(118f, 420f, 118f, 411f)
                quadTo(118f, 402f, 122.5f, 395f)
                quadTo(127f, 388f, 137f, 384f)
                lineTo(778f, 143f)
                quadTo(787f, 139f, 795.5f, 141.5f)
                quadTo(804f, 144f, 810f, 150f)
                quadTo(816f, 156f, 818.5f, 164.5f)
                quadTo(821f, 173f, 817f, 182f)
                lineTo(576f, 823f)
                quadTo(572f, 833f, 565f, 837.5f)
                quadTo(558f, 842f, 549f, 842f)
                quadTo(540f, 842f, 532f, 837.5f)
                quadTo(524f, 833f, 520f, 823f)
                lineTo(413f, 547f)
                close()
                moveTo(545f, 726f)
                lineTo(737f, 223f)
                lineTo(235f, 415f)
                lineTo(459f, 501f)
                lineTo(545f, 726f)
                close()
                moveTo(459f, 501f)
                close()
            }
        }.build()
        return _NearMe!!
    }

@Suppress("ObjectPropertyName")
private var _NearMe: ImageVector? = null
