package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Paid: ImageVector
    get() {
        if (_Paid != null) {
            return _Paid!!
        }
        _Paid = ImageVector.Builder(
            name = "Paid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 767f)
                lineTo(506f, 767f)
                lineTo(506f, 715f)
                quadTo(567f, 708f, 601f, 677.5f)
                quadTo(635f, 647f, 635f, 596f)
                quadTo(635f, 545f, 606f, 513f)
                quadTo(577f, 481f, 508f, 452f)
                quadTo(450f, 428f, 424f, 409f)
                quadTo(398f, 390f, 398f, 358f)
                quadTo(398f, 327f, 420.5f, 309f)
                quadTo(443f, 291f, 482f, 291f)
                quadTo(512f, 291f, 534f, 305f)
                quadTo(556f, 319f, 571f, 347f)
                lineTo(619f, 324f)
                quadTo(602f, 289f, 574f, 269f)
                quadTo(546f, 249f, 508f, 245f)
                lineTo(508f, 194f)
                lineTo(453f, 194f)
                lineTo(453f, 245f)
                quadTo(402f, 252f, 372.5f, 282.5f)
                quadTo(343f, 313f, 343f, 358f)
                quadTo(343f, 407f, 373f, 436f)
                quadTo(403f, 465f, 463f, 490f)
                quadTo(530f, 518f, 555f, 540.5f)
                quadTo(580f, 563f, 580f, 596f)
                quadTo(580f, 628f, 553.5f, 647.5f)
                quadTo(527f, 667f, 487f, 667f)
                quadTo(448f, 667f, 417.5f, 645f)
                quadTo(387f, 623f, 375f, 585f)
                lineTo(324f, 602f)
                quadTo(345f, 648f, 375.5f, 674.5f)
                quadTo(406f, 701f, 451f, 713f)
                lineTo(451f, 767f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Paid!!
    }

@Suppress("ObjectPropertyName")
private var _Paid: ImageVector? = null
