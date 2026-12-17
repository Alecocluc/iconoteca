package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EnergyProgramSaving: ImageVector
    get() {
        if (_EnergyProgramSaving != null) {
            return _EnergyProgramSaving!!
        }
        _EnergyProgramSaving = ImageVector.Builder(
            name = "EnergyProgramSaving",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(460f, 670f)
                quadTo(530.83f, 670f, 580.42f, 620.42f)
                quadTo(630f, 570.83f, 630f, 500f)
                lineTo(630f, 330f)
                lineTo(460f, 330f)
                quadTo(389.17f, 330f, 339.58f, 379.58f)
                quadTo(290f, 429.17f, 290f, 500f)
                quadTo(290f, 526.35f, 298.5f, 550.68f)
                quadTo(307f, 575f, 321f, 597f)
                lineTo(299f, 619f)
                quadTo(290f, 628f, 290f, 640f)
                quadTo(290f, 652f, 299f, 661f)
                quadTo(308f, 670f, 320f, 670f)
                quadTo(332f, 670f, 341f, 661f)
                lineTo(363f, 639f)
                quadTo(385f, 653f, 409.32f, 661.5f)
                quadTo(433.65f, 670f, 460f, 670f)
                close()
                moveTo(480f, 920f)
                lineTo(342f, 812f)
                lineTo(169f, 791f)
                lineTo(148f, 618f)
                lineTo(40f, 480f)
                lineTo(148f, 342f)
                lineTo(169f, 169f)
                lineTo(342f, 148f)
                lineTo(480f, 40f)
                lineTo(618f, 148f)
                lineTo(791f, 169f)
                lineTo(812f, 342f)
                lineTo(920f, 480f)
                lineTo(812f, 618f)
                lineTo(791f, 791f)
                lineTo(618f, 812f)
                lineTo(480f, 920f)
                close()
                moveTo(501f, 501f)
                quadTo(510f, 492.2f, 510f, 480.1f)
                quadTo(510f, 468f, 501f, 459f)
                quadTo(492f, 450f, 479.9f, 450f)
                quadTo(467.8f, 450f, 459f, 459f)
                lineTo(385f, 533f)
                quadTo(376f, 542.07f, 376f, 554.53f)
                quadTo(376f, 567f, 384.84f, 576f)
                quadTo(393.68f, 585f, 405.84f, 585f)
                quadTo(418f, 585f, 427f, 576f)
                lineTo(501f, 501f)
                close()
            }
        }.build()
        return _EnergyProgramSaving!!
    }

@Suppress("ObjectPropertyName")
private var _EnergyProgramSaving: ImageVector? = null
