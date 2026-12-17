package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PolicyAlert: ImageVector
    get() {
        if (_PolicyAlert != null) {
            return _PolicyAlert!!
        }
        _PolicyAlert = ImageVector.Builder(
            name = "PolicyAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(340f, 845f, 250f, 717.5f)
                quadTo(160f, 590f, 160f, 438f)
                lineTo(160f, 200f)
                lineTo(480f, 80f)
                lineTo(800f, 200f)
                lineTo(800f, 440f)
                lineTo(740f, 440f)
                lineTo(740f, 689f)
                lineTo(604f, 558f)
                quadTo(617f, 541f, 623f, 520f)
                quadTo(629f, 499f, 629f, 478f)
                quadTo(629f, 415f, 585.5f, 371.5f)
                quadTo(542f, 328f, 480f, 328f)
                quadTo(418f, 328f, 374.5f, 371.5f)
                quadTo(331f, 415f, 331f, 478f)
                quadTo(331f, 540f, 374.5f, 583f)
                quadTo(418f, 626f, 480f, 626f)
                quadTo(502f, 626f, 523f, 619f)
                quadTo(544f, 612f, 563f, 601f)
                lineTo(702f, 736f)
                quadTo(657f, 787f, 602f, 825f)
                quadTo(547f, 863f, 480f, 880f)
                close()
                moveTo(543f, 540.5f)
                quadTo(569f, 515f, 569f, 478f)
                quadTo(569f, 440f, 543f, 414f)
                quadTo(517f, 388f, 480f, 388f)
                quadTo(443f, 388f, 417f, 414f)
                quadTo(391f, 440f, 391f, 478f)
                quadTo(391f, 515f, 417f, 540.5f)
                quadTo(443f, 566f, 480f, 566f)
                quadTo(517f, 566f, 543f, 540.5f)
                close()
                moveTo(828.5f, 871.5f)
                quadTo(820f, 863f, 820f, 850f)
                quadTo(820f, 837f, 828.5f, 828.5f)
                quadTo(837f, 820f, 850f, 820f)
                quadTo(863f, 820f, 871.5f, 828.5f)
                quadTo(880f, 837f, 880f, 850f)
                quadTo(880f, 863f, 871.5f, 871.5f)
                quadTo(863f, 880f, 850f, 880f)
                quadTo(837f, 880f, 828.5f, 871.5f)
                close()
                moveTo(820f, 760f)
                lineTo(820f, 500f)
                lineTo(880f, 500f)
                lineTo(880f, 760f)
                lineTo(820f, 760f)
                close()
            }
        }.build()
        return _PolicyAlert!!
    }

@Suppress("ObjectPropertyName")
private var _PolicyAlert: ImageVector? = null
