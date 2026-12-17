package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowUploadProgress: ImageVector
    get() {
        if (_ArrowUploadProgress != null) {
            return _ArrowUploadProgress!!
        }
        _ArrowUploadProgress = ImageVector.Builder(
            name = "ArrowUploadProgress",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(436f, 878f)
                quadTo(360f, 870f, 295f, 836f)
                quadTo(230f, 802f, 182f, 748f)
                quadTo(134f, 694f, 107f, 625f)
                quadTo(80f, 556f, 80f, 479f)
                quadTo(80f, 324f, 182f, 210f)
                quadTo(284f, 96f, 437f, 80f)
                lineTo(437f, 140f)
                quadTo(309f, 159f, 224.5f, 255f)
                quadTo(140f, 351f, 140f, 479f)
                quadTo(140f, 607f, 224f, 703f)
                quadTo(308f, 799f, 436f, 818f)
                lineTo(436f, 878f)
                close()
                moveTo(450f, 680f)
                lineTo(450f, 396f)
                lineTo(323f, 523f)
                lineTo(280f, 480f)
                lineTo(480f, 280f)
                lineTo(680f, 480f)
                lineTo(637f, 523f)
                lineTo(510f, 396f)
                lineTo(510f, 680f)
                lineTo(450f, 680f)
                close()
                moveTo(524f, 878f)
                lineTo(524f, 818f)
                quadTo(570f, 812f, 612.5f, 794.5f)
                quadTo(655f, 777f, 691f, 748f)
                lineTo(735f, 792f)
                quadTo(689f, 827f, 635.5f, 850f)
                quadTo(582f, 873f, 524f, 878f)
                close()
                moveTo(692f, 211f)
                quadTo(654f, 184f, 612f, 165.5f)
                quadTo(570f, 147f, 524f, 140f)
                lineTo(524f, 80f)
                quadTo(582f, 87f, 635f, 109.5f)
                quadTo(688f, 132f, 735f, 167f)
                lineTo(692f, 211f)
                close()
                moveTo(792f, 730f)
                lineTo(749f, 688f)
                quadTo(778f, 651f, 795f, 608.5f)
                quadTo(812f, 566f, 818f, 520f)
                lineTo(879f, 520f)
                quadTo(872f, 578f, 850f, 631.5f)
                quadTo(828f, 685f, 792f, 730f)
                close()
                moveTo(818f, 438f)
                quadTo(812f, 392f, 795f, 349f)
                quadTo(778f, 306f, 749f, 270f)
                lineTo(796f, 229f)
                quadTo(831f, 275f, 852f, 328f)
                quadTo(873f, 381f, 879f, 438f)
                lineTo(818f, 438f)
                close()
            }
        }.build()
        return _ArrowUploadProgress!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUploadProgress: ImageVector? = null
