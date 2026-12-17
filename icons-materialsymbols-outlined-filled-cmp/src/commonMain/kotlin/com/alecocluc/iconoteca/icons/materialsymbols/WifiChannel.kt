package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiChannel: ImageVector
    get() {
        if (_WifiChannel != null) {
            return _WifiChannel!!
        }
        _WifiChannel = ImageVector.Builder(
            name = "WifiChannel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                quadTo(130f, 752f, 149.5f, 647.5f)
                quadTo(169f, 543f, 201f, 461f)
                quadTo(227f, 393f, 257.5f, 356.5f)
                quadTo(288f, 320f, 320f, 320f)
                quadTo(340f, 320f, 361f, 340.5f)
                quadTo(382f, 361f, 402f, 397f)
                quadTo(422f, 433f, 439f, 482.5f)
                quadTo(456f, 532f, 468f, 591f)
                quadTo(480f, 488f, 499f, 402f)
                quadTo(518f, 316f, 541f, 253f)
                quadTo(564f, 190f, 589f, 155f)
                quadTo(614f, 120f, 640f, 120f)
                quadTo(675f, 120f, 706f, 170.5f)
                quadTo(737f, 221f, 763f, 315f)
                quadTo(795f, 431f, 813.5f, 575.5f)
                quadTo(832f, 720f, 840f, 840f)
                lineTo(778f, 840f)
                quadTo(751f, 741f, 709.5f, 669.5f)
                quadTo(668f, 598f, 640f, 590f)
                quadTo(615f, 598f, 576f, 670f)
                quadTo(537f, 742f, 512f, 840f)
                lineTo(449f, 840f)
                quadTo(438f, 749f, 423f, 673.5f)
                quadTo(408f, 598f, 391f, 538f)
                quadTo(374f, 478f, 355.5f, 438f)
                quadTo(337f, 398f, 320f, 380f)
                quadTo(295f, 406f, 274f, 448f)
                quadTo(253f, 490f, 236f, 547f)
                quadTo(219f, 604f, 205f, 676.5f)
                quadTo(191f, 749f, 180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(522f, 653f)
                quadTo(548f, 594f, 578.5f, 562f)
                quadTo(609f, 530f, 640f, 530f)
                quadTo(672f, 530f, 705.5f, 563f)
                quadTo(739f, 596f, 763f, 653f)
                quadTo(755f, 570f, 742.5f, 492.5f)
                quadTo(730f, 415f, 714f, 351f)
                quadTo(698f, 287f, 679f, 242.5f)
                quadTo(660f, 198f, 640f, 182f)
                quadTo(622f, 196f, 604.5f, 239f)
                quadTo(587f, 282f, 572f, 345f)
                quadTo(557f, 408f, 544f, 486.5f)
                quadTo(531f, 565f, 522f, 653f)
                close()
            }
        }.build()
        return _WifiChannel!!
    }

@Suppress("ObjectPropertyName")
private var _WifiChannel: ImageVector? = null
