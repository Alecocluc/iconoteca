package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShareLocation: ImageVector
    get() {
        if (_ShareLocation != null) {
            return _ShareLocation!!
        }
        _ShareLocation = ImageVector.Builder(
            name = "ShareLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(522f, 878f)
                lineTo(522f, 818f)
                quadTo(567f, 812f, 609.5f, 794.5f)
                quadTo(652f, 777f, 689f, 748f)
                lineTo(730f, 792f)
                quadTo(684f, 830f, 632f, 851f)
                quadTo(580f, 872f, 522f, 878f)
                close()
                moveTo(791f, 730f)
                lineTo(748f, 689f)
                quadTo(775f, 653f, 793f, 611.5f)
                quadTo(811f, 570f, 818f, 522f)
                lineTo(879f, 522f)
                quadTo(871f, 582f, 848.5f, 634.5f)
                quadTo(826f, 687f, 791f, 730f)
                close()
                moveTo(818f, 438f)
                quadTo(811f, 390f, 793f, 349f)
                quadTo(775f, 308f, 748f, 271f)
                lineTo(791f, 230f)
                quadTo(829f, 280f, 849f, 329f)
                quadTo(869f, 378f, 879f, 438f)
                lineTo(818f, 438f)
                close()
                moveTo(437f, 878f)
                quadTo(284f, 861f, 182.5f, 747.5f)
                quadTo(81f, 634f, 81f, 480f)
                quadTo(81f, 326f, 182.5f, 212.5f)
                quadTo(284f, 99f, 437f, 82f)
                lineTo(437f, 142f)
                quadTo(309f, 159f, 225f, 255f)
                quadTo(141f, 351f, 141f, 480f)
                quadTo(141f, 609f, 225f, 705f)
                quadTo(309f, 801f, 437f, 818f)
                lineTo(437f, 878f)
                close()
                moveTo(690f, 212f)
                quadTo(651f, 185f, 608.5f, 167.5f)
                quadTo(566f, 150f, 524f, 142f)
                lineTo(524f, 82f)
                quadTo(578f, 90f, 631f, 111f)
                quadTo(684f, 132f, 730f, 168f)
                lineTo(690f, 212f)
                close()
                moveTo(480f, 691f)
                quadTo(420f, 640f, 366.5f, 581f)
                quadTo(313f, 522f, 313f, 444f)
                quadTo(313f, 373f, 361.5f, 322.5f)
                quadTo(410f, 272f, 480f, 272f)
                quadTo(550f, 272f, 598.5f, 322.5f)
                quadTo(647f, 373f, 647f, 444f)
                quadTo(647f, 522f, 593.5f, 581f)
                quadTo(540f, 640f, 480f, 691f)
                close()
                moveTo(480f, 482f)
                quadTo(499f, 482f, 512f, 469f)
                quadTo(525f, 456f, 525f, 437f)
                quadTo(525f, 420f, 512f, 406f)
                quadTo(499f, 392f, 480f, 392f)
                quadTo(461f, 392f, 448f, 406f)
                quadTo(435f, 420f, 435f, 437f)
                quadTo(435f, 456f, 448f, 469f)
                quadTo(461f, 482f, 480f, 482f)
                close()
            }
        }.build()
        return _ShareLocation!!
    }

@Suppress("ObjectPropertyName")
private var _ShareLocation: ImageVector? = null
