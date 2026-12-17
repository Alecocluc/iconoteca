package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BloodPressure: ImageVector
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
                moveTo(765f, 623f)
                quadTo(771f, 617f, 771f, 609f)
                quadTo(771f, 601f, 765f, 595f)
                quadTo(759f, 589f, 751f, 589f)
                quadTo(743f, 589f, 737f, 595f)
                lineTo(674f, 657f)
                quadTo(668f, 663f, 668f, 671.5f)
                quadTo(668f, 680f, 674f, 686f)
                quadTo(680f, 692f, 688.5f, 692f)
                quadTo(697f, 692f, 703f, 686f)
                lineTo(765f, 623f)
                close()
                moveTo(545.5f, 814.5f)
                quadTo(490f, 759f, 490f, 680f)
                quadTo(490f, 601f, 545.5f, 545.5f)
                quadTo(601f, 490f, 680f, 490f)
                quadTo(759f, 490f, 814.5f, 545.5f)
                quadTo(870f, 601f, 870f, 680f)
                quadTo(870f, 759f, 814.5f, 814.5f)
                quadTo(759f, 870f, 680f, 870f)
                quadTo(601f, 870f, 545.5f, 814.5f)
                close()
                moveTo(80f, 450f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 481f)
                quadTo(880f, 493f, 868f, 498f)
                quadTo(856f, 503f, 847f, 494f)
                quadTo(813f, 463f, 770f, 446.5f)
                quadTo(727f, 430f, 680f, 430f)
                quadTo(643f, 430f, 609.5f, 440f)
                quadTo(576f, 450f, 547f, 468f)
                lineTo(467f, 307f)
                quadTo(463f, 299f, 455.5f, 295.5f)
                quadTo(448f, 292f, 440f, 292f)
                quadTo(432f, 292f, 424.5f, 295.5f)
                quadTo(417f, 299f, 413f, 307f)
                lineTo(280f, 573f)
                lineTo(226f, 467f)
                quadTo(222f, 459f, 215f, 454.5f)
                quadTo(208f, 450f, 200f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 510f)
                lineTo(181f, 510f)
                lineTo(252f, 654f)
                quadTo(257f, 662f, 264f, 666f)
                quadTo(271f, 670f, 280f, 670f)
                quadTo(288f, 670f, 295f, 666f)
                quadTo(302f, 662f, 306f, 654f)
                lineTo(440f, 388f)
                lineTo(499f, 508f)
                quadTo(467f, 542f, 448.5f, 585.5f)
                quadTo(430f, 629f, 430f, 680f)
                quadTo(430f, 702f, 433.5f, 723.5f)
                quadTo(437f, 745f, 445f, 765f)
                quadTo(450f, 778f, 442.5f, 789f)
                quadTo(435f, 800f, 422f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _BloodPressure!!
    }

@Suppress("ObjectPropertyName")
private var _BloodPressure: ImageVector? = null
