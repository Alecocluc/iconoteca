package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PhysicalTherapy: ImageVector
    get() {
        if (_PhysicalTherapy != null) {
            return _PhysicalTherapy!!
        }
        _PhysicalTherapy = ImageVector.Builder(
            name = "PhysicalTherapy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(609f, 887f)
                quadTo(617f, 890f, 624f, 889f)
                quadTo(631f, 888f, 637f, 884f)
                quadTo(643f, 880f, 646.5f, 873.5f)
                quadTo(650f, 867f, 650f, 859f)
                lineTo(650f, 690f)
                quadTo(650f, 677f, 641.5f, 668.5f)
                quadTo(633f, 660f, 620f, 660f)
                lineTo(375f, 660f)
                quadTo(349f, 660f, 332.5f, 676f)
                quadTo(316f, 692f, 312f, 713f)
                quadTo(308f, 734f, 317.5f, 755f)
                quadTo(327f, 776f, 353f, 786f)
                lineTo(609f, 887f)
                close()
                moveTo(769f, 440f)
                quadTo(798f, 440f, 819f, 461f)
                quadTo(840f, 482f, 840f, 512f)
                quadTo(840f, 535f, 826.5f, 553f)
                quadTo(813f, 571f, 791f, 577f)
                lineTo(710f, 600f)
                lineTo(375f, 600f)
                quadTo(323f, 600f, 286.5f, 636.5f)
                quadTo(250f, 673f, 250f, 725f)
                quadTo(250f, 745f, 257f, 764f)
                quadTo(264f, 783f, 277f, 800f)
                lineTo(150f, 800f)
                quadTo(137f, 800f, 128.5f, 791.5f)
                quadTo(120f, 783f, 120f, 770f)
                lineTo(120f, 640f)
                quadTo(120f, 557f, 178.5f, 498.5f)
                quadTo(237f, 440f, 320f, 440f)
                lineTo(769f, 440f)
                close()
                moveTo(513f, 127f)
                quadTo(560f, 174f, 560f, 240f)
                quadTo(560f, 306f, 513f, 353f)
                quadTo(466f, 400f, 400f, 400f)
                quadTo(334f, 400f, 287f, 353f)
                quadTo(240f, 306f, 240f, 240f)
                quadTo(240f, 174f, 287f, 127f)
                quadTo(334f, 80f, 400f, 80f)
                quadTo(466f, 80f, 513f, 127f)
                close()
            }
        }.build()
        return _PhysicalTherapy!!
    }

@Suppress("ObjectPropertyName")
private var _PhysicalTherapy: ImageVector? = null
