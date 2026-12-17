package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Symptoms: ImageVector
    get() {
        if (_Symptoms != null) {
            return _Symptoms!!
        }
        _Symptoms = ImageVector.Builder(
            name = "Symptoms",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(751f, 855f)
                quadTo(688f, 855f, 644.5f, 811f)
                quadTo(601f, 767f, 600f, 704f)
                quadTo(600f, 673f, 613f, 644.5f)
                quadTo(626f, 616f, 649f, 595f)
                lineTo(751f, 499f)
                lineTo(852f, 595f)
                quadTo(875f, 616f, 887.5f, 644f)
                quadTo(900f, 672f, 901f, 703f)
                quadTo(901f, 766f, 857.5f, 810.5f)
                quadTo(814f, 855f, 751f, 855f)
                close()
                moveTo(400.5f, 539.5f)
                quadTo(368f, 507f, 368f, 460f)
                quadTo(368f, 413f, 400.5f, 380.5f)
                quadTo(433f, 348f, 480f, 348f)
                quadTo(527f, 348f, 559.5f, 380.5f)
                quadTo(592f, 413f, 592f, 460f)
                quadTo(592f, 507f, 559.5f, 539.5f)
                quadTo(527f, 572f, 480f, 572f)
                quadTo(433f, 572f, 400.5f, 539.5f)
                close()
                moveTo(480f, 760f)
                quadTo(334f, 760f, 216f, 677f)
                quadTo(98f, 594f, 40f, 460f)
                quadTo(98f, 326f, 216f, 243f)
                quadTo(334f, 160f, 480f, 160f)
                quadTo(626f, 160f, 744f, 243f)
                quadTo(862f, 326f, 920f, 460f)
                quadTo(911f, 480f, 900.5f, 499.5f)
                quadTo(890f, 519f, 878f, 537f)
                lineTo(751f, 417f)
                lineTo(640f, 521f)
                quadTo(645f, 507f, 648f, 491.5f)
                quadTo(651f, 476f, 651f, 460f)
                quadTo(651f, 389f, 601.5f, 339.5f)
                quadTo(552f, 290f, 481f, 290f)
                quadTo(410f, 290f, 360f, 339.5f)
                quadTo(310f, 389f, 310f, 460f)
                quadTo(310f, 531f, 360f, 581f)
                quadTo(410f, 631f, 481f, 631f)
                quadTo(504f, 631f, 524.5f, 625.5f)
                quadTo(545f, 620f, 564f, 609f)
                quadTo(547f, 643f, 542.5f, 680.5f)
                quadTo(538f, 718f, 548f, 755f)
                quadTo(531f, 758f, 514f, 759f)
                quadTo(497f, 760f, 480f, 760f)
                close()
            }
        }.build()
        return _Symptoms!!
    }

@Suppress("ObjectPropertyName")
private var _Symptoms: ImageVector? = null
