package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BloodPressure: ImageVector
    get() {
        if (_BloodPressure != null) {
            return _BloodPressure!!
        }
        _BloodPressure = ImageVector.Builder(
            name = "BloodPressure",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(545.5f, 814.39f)
                quadTo(490f, 758.79f, 490f, 679.89f)
                quadTo(490f, 601f, 545.61f, 545.5f)
                quadTo(601.21f, 490f, 680.11f, 490f)
                quadTo(759f, 490f, 814.5f, 545.61f)
                quadTo(870f, 601.21f, 870f, 680.11f)
                quadTo(870f, 759f, 814.39f, 814.5f)
                quadTo(758.79f, 870f, 679.89f, 870f)
                quadTo(601f, 870f, 545.5f, 814.39f)
                close()
                moveTo(688f, 700f)
                lineTo(779f, 609f)
                lineTo(751f, 581f)
                lineTo(660f, 672f)
                lineTo(688f, 700f)
                close()
                moveTo(80f, 450f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 530f)
                quadTo(845f, 482f, 792.5f, 456f)
                quadTo(740f, 430f, 680f, 430f)
                quadTo(643.07f, 430f, 609.53f, 440f)
                quadTo(576f, 450f, 547f, 468f)
                lineTo(467f, 307f)
                quadTo(463f, 299f, 455.62f, 295.5f)
                quadTo(448.24f, 292f, 440.12f, 292f)
                quadTo(432f, 292f, 424.5f, 295.5f)
                quadTo(417f, 299f, 413f, 307f)
                lineTo(280f, 573f)
                lineTo(226f, 467f)
                quadTo(222.29f, 459.27f, 215.23f, 454.64f)
                quadTo(208.17f, 450f, 200f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 510f)
                lineTo(181f, 510f)
                lineTo(252f, 654f)
                quadTo(257f, 662f, 264.01f, 666f)
                quadTo(271.02f, 670f, 279.88f, 670f)
                quadTo(288f, 670f, 295.13f, 666f)
                quadTo(302.25f, 662f, 306f, 654f)
                lineTo(440f, 388f)
                lineTo(499f, 508f)
                quadTo(467.15f, 541.69f, 448.58f, 585.58f)
                quadTo(430f, 629.46f, 430f, 680f)
                quadTo(430f, 712f, 438f, 742f)
                quadTo(446f, 772f, 461f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _BloodPressure!!
    }

@Suppress("ObjectPropertyName")
private var _BloodPressure: ImageVector? = null
