package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FileUploadOff: ImageVector
    get() {
        if (_FileUploadOff != null) {
            return _FileUploadOff!!
        }
        _FileUploadOff = ImageVector.Builder(
            name = "FileUploadOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 276f)
                lineTo(510f, 424f)
                lineTo(450f, 364f)
                lineTo(450f, 276f)
                lineTo(406f, 320f)
                lineTo(363f, 277f)
                lineTo(459f, 181f)
                quadTo(464f, 176f, 469f, 174f)
                quadTo(474f, 172f, 480f, 172f)
                quadTo(486f, 172f, 491f, 174f)
                quadTo(496f, 176f, 501f, 181f)
                lineTo(652f, 332f)
                quadTo(661f, 341f, 661f, 353f)
                quadTo(661f, 365f, 652f, 374f)
                quadTo(643f, 383f, 630.5f, 383f)
                quadTo(618f, 383f, 609f, 374f)
                lineTo(510f, 276f)
                close()
                moveTo(450f, 450f)
                lineTo(510f, 510f)
                lineTo(510f, 617f)
                quadTo(510f, 630f, 501.5f, 638.5f)
                quadTo(493f, 647f, 480f, 647f)
                quadTo(467f, 647f, 458.5f, 638.5f)
                quadTo(450f, 630f, 450f, 617f)
                lineTo(450f, 450f)
                close()
                moveTo(714f, 800f)
                lineTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 627f)
                quadTo(160f, 614f, 168.5f, 605.5f)
                quadTo(177f, 597f, 190f, 597f)
                quadTo(203f, 597f, 211.5f, 605.5f)
                quadTo(220f, 614f, 220f, 627f)
                lineTo(220f, 740f)
                lineTo(654f, 740f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(714f, 800f)
                close()
                moveTo(800f, 718f)
                lineTo(740f, 658f)
                lineTo(740f, 627f)
                quadTo(740f, 614f, 748.5f, 605.5f)
                quadTo(757f, 597f, 770f, 597f)
                quadTo(783f, 597f, 791.5f, 605.5f)
                quadTo(800f, 614f, 800f, 627f)
                lineTo(800f, 718f)
                close()
            }
        }.build()
        return _FileUploadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileUploadOff: ImageVector? = null
