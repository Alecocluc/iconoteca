package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalLibrary: ImageVector
    get() {
        if (_LocalLibrary != null) {
            return _LocalLibrary!!
        }
        _LocalLibrary = ImageVector.Builder(
            name = "LocalLibrary",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 702f)
                lineTo(120f, 394f)
                quadTo(120f, 368f, 140f, 350f)
                quadTo(160f, 332f, 186f, 334f)
                quadTo(272f, 342f, 344.5f, 386.5f)
                quadTo(417f, 431f, 480f, 491f)
                quadTo(543f, 431f, 615.5f, 386.5f)
                quadTo(688f, 342f, 774f, 334f)
                quadTo(800f, 332f, 820f, 350f)
                quadTo(840f, 368f, 840f, 394f)
                lineTo(840f, 702f)
                quadTo(840f, 725f, 824f, 742f)
                quadTo(808f, 759f, 785f, 761f)
                quadTo(712f, 767f, 643f, 796f)
                quadTo(574f, 825f, 517f, 870f)
                quadTo(509f, 877f, 499.5f, 880f)
                quadTo(490f, 883f, 480f, 883f)
                quadTo(470f, 883f, 460.5f, 880f)
                quadTo(451f, 877f, 443f, 870f)
                quadTo(386f, 825f, 317f, 796f)
                quadTo(248f, 767f, 175f, 761f)
                quadTo(152f, 759f, 136f, 742f)
                quadTo(120f, 725f, 120f, 702f)
                close()
                moveTo(373.5f, 303.5f)
                quadTo(329f, 259f, 329f, 194f)
                quadTo(329f, 129f, 373.5f, 84.5f)
                quadTo(418f, 40f, 483f, 40f)
                quadTo(548f, 40f, 592.5f, 84.5f)
                quadTo(637f, 129f, 637f, 194f)
                quadTo(637f, 259f, 592.5f, 303.5f)
                quadTo(548f, 348f, 483f, 348f)
                quadTo(418f, 348f, 373.5f, 303.5f)
                close()
            }
        }.build()
        return _LocalLibrary!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLibrary: ImageVector? = null
