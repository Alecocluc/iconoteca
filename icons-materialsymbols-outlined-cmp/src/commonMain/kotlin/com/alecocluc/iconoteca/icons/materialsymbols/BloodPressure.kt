package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BloodPressure: ImageVector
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
                moveTo(80f, 390f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 480f)
                lineTo(820f, 480f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(280f, 670f)
                quadTo(271f, 670f, 264f, 666f)
                quadTo(257f, 662f, 252f, 654f)
                lineTo(181f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(200f, 450f)
                quadTo(207.81f, 450f, 214.9f, 454.5f)
                quadTo(222f, 459f, 226f, 467f)
                lineTo(280f, 573f)
                lineTo(413f, 307f)
                quadTo(417f, 299f, 424.38f, 295.5f)
                quadTo(431.76f, 292f, 439.88f, 292f)
                quadTo(448f, 292f, 455.5f, 295.5f)
                quadTo(463f, 299f, 467f, 307f)
                lineTo(547f, 468f)
                quadTo(534f, 476f, 522f, 486.5f)
                quadTo(510f, 497f, 499f, 508f)
                lineTo(440f, 388f)
                lineTo(306f, 654f)
                quadTo(302.39f, 662f, 295.17f, 666f)
                quadTo(287.94f, 670f, 280f, 670f)
                close()
                moveTo(461f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                lineTo(437f, 740f)
                quadTo(441f, 756f, 447f, 771f)
                quadTo(453f, 786f, 461f, 800f)
                close()
                moveTo(480f, 480f)
                close()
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
            }
        }.build()
        return _BloodPressure!!
    }

@Suppress("ObjectPropertyName")
private var _BloodPressure: ImageVector? = null
