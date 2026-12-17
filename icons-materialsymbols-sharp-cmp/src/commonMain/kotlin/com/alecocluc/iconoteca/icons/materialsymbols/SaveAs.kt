package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SaveAs: ImageVector
    get() {
        if (_SaveAs != null) {
            return _SaveAs!!
        }
        _SaveAs = ImageVector.Builder(
            name = "SaveAs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(683f, 120f)
                lineTo(840f, 277f)
                lineTo(840f, 394f)
                lineTo(780f, 454f)
                lineTo(780f, 304f)
                lineTo(656f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(460f, 780f)
                lineTo(460f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(520f, 920f)
                lineTo(520f, 797f)
                lineTo(783f, 535f)
                lineTo(905f, 657f)
                lineTo(643f, 920f)
                lineTo(520f, 920f)
                close()
                moveTo(820f, 657f)
                lineTo(783f, 620f)
                lineTo(820f, 657f)
                close()
                moveTo(580f, 860f)
                lineTo(618f, 860f)
                lineTo(739f, 738f)
                lineTo(721f, 719f)
                lineTo(702f, 701f)
                lineTo(580f, 822f)
                lineTo(580f, 860f)
                close()
                moveTo(721f, 719f)
                lineTo(702f, 701f)
                lineTo(739f, 738f)
                lineTo(721f, 719f)
                close()
                moveTo(233f, 376f)
                lineTo(591f, 376f)
                lineTo(591f, 233f)
                lineTo(233f, 233f)
                lineTo(233f, 376f)
                close()
                moveTo(480f, 715f)
                quadTo(494f, 715f, 507f, 712f)
                quadTo(520f, 709f, 531f, 702f)
                lineTo(570f, 662f)
                quadTo(577f, 651f, 580.5f, 638f)
                quadTo(584f, 625f, 584f, 611f)
                quadTo(584f, 567.67f, 553.74f, 537.33f)
                quadTo(523.47f, 507f, 480.24f, 507f)
                quadTo(437f, 507f, 406.5f, 537.26f)
                quadTo(376f, 567.53f, 376f, 610.76f)
                quadTo(376f, 654f, 406.33f, 684.5f)
                quadTo(436.67f, 715f, 480f, 715f)
                close()
            }
        }.build()
        return _SaveAs!!
    }

@Suppress("ObjectPropertyName")
private var _SaveAs: ImageVector? = null
