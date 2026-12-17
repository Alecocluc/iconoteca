package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 627f)
                quadTo(160f, 614.25f, 168.68f, 605.62f)
                quadTo(177.35f, 597f, 190.18f, 597f)
                quadTo(203f, 597f, 211.5f, 605.62f)
                quadTo(220f, 614.25f, 220f, 627f)
                lineTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 627f)
                quadTo(740f, 614.25f, 748.68f, 605.62f)
                quadTo(757.35f, 597f, 770.18f, 597f)
                quadTo(783f, 597f, 791.5f, 605.62f)
                quadTo(800f, 614.25f, 800f, 627f)
                lineTo(800f, 740f)
                quadTo(800f, 764f, 782f, 782f)
                quadTo(764f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(450f, 276f)
                lineTo(351f, 375f)
                quadTo(342.2f, 384f, 330.1f, 383.5f)
                quadTo(318f, 383f, 308.61f, 374f)
                quadTo(300f, 365f, 300f, 352.5f)
                quadTo(300f, 340f, 309f, 331f)
                lineTo(459f, 181f)
                quadTo(464f, 176f, 469.13f, 174f)
                quadTo(474.27f, 172f, 480.13f, 172f)
                quadTo(486f, 172f, 491f, 174f)
                quadTo(496f, 176f, 501f, 181f)
                lineTo(652f, 332f)
                quadTo(661f, 341f, 661f, 353f)
                quadTo(661f, 365f, 652.39f, 374f)
                quadTo(643f, 383f, 630.5f, 383f)
                quadTo(618f, 383f, 609f, 374f)
                lineTo(510f, 276f)
                lineTo(510f, 617f)
                quadTo(510f, 629.75f, 501.32f, 638.37f)
                quadTo(492.65f, 647f, 479.82f, 647f)
                quadTo(467f, 647f, 458.5f, 638.37f)
                quadTo(450f, 629.75f, 450f, 617f)
                lineTo(450f, 276f)
                close()
            }
        }.build()
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
