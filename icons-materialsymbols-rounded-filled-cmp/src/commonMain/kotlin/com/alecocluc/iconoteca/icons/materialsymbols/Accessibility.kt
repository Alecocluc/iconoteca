package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Accessibility: ImageVector
    get() {
        if (_Accessibility != null) {
            return _Accessibility!!
        }
        _Accessibility = ImageVector.Builder(
            name = "Accessibility",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.5f, 204.58f)
                quadTo(407f, 183.16f, 407f, 153.08f)
                quadTo(407f, 123f, 428.42f, 101.5f)
                quadTo(449.84f, 80f, 479.92f, 80f)
                quadTo(510f, 80f, 531.5f, 101.42f)
                quadTo(553f, 122.84f, 553f, 152.92f)
                quadTo(553f, 183f, 531.58f, 204.5f)
                quadTo(510.16f, 226f, 480.08f, 226f)
                quadTo(450f, 226f, 428.5f, 204.58f)
                close()
                moveTo(372f, 850f)
                lineTo(372f, 347f)
                lineTo(150f, 347f)
                quadTo(137.25f, 347f, 128.63f, 338.32f)
                quadTo(120f, 329.65f, 120f, 316.82f)
                quadTo(120f, 304f, 128.63f, 295.5f)
                quadTo(137.25f, 287f, 150f, 287f)
                lineTo(810f, 287f)
                quadTo(822.75f, 287f, 831.38f, 295.68f)
                quadTo(840f, 304.35f, 840f, 317.18f)
                quadTo(840f, 330f, 831.38f, 338.5f)
                quadTo(822.75f, 347f, 810f, 347f)
                lineTo(588f, 347f)
                lineTo(588f, 850f)
                quadTo(588f, 862.75f, 579.32f, 871.37f)
                quadTo(570.65f, 880f, 557.82f, 880f)
                quadTo(545f, 880f, 536.5f, 871.37f)
                quadTo(528f, 862.75f, 528f, 850f)
                lineTo(528f, 620f)
                lineTo(432f, 620f)
                lineTo(432f, 850f)
                quadTo(432f, 862.75f, 423.32f, 871.37f)
                quadTo(414.65f, 880f, 401.82f, 880f)
                quadTo(389f, 880f, 380.5f, 871.37f)
                quadTo(372f, 862.75f, 372f, 850f)
                close()
            }
        }.build()
        return _Accessibility!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility: ImageVector? = null
