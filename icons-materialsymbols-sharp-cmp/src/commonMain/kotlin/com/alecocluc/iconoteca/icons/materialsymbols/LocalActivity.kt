package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalActivity: ImageVector
    get() {
        if (_LocalActivity != null) {
            return _LocalActivity!!
        }
        _LocalActivity = ImageVector.Builder(
            name = "LocalActivity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 642f)
                lineTo(480f, 561f)
                lineTo(584f, 642f)
                lineTo(544f, 514f)
                lineTo(642f, 432f)
                lineTo(522f, 432f)
                lineTo(480f, 310f)
                lineTo(438f, 432f)
                lineTo(318f, 432f)
                lineTo(416f, 514f)
                lineTo(376f, 642f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 587f)
                quadTo(117f, 579f, 141.5f, 549.5f)
                quadTo(166f, 520f, 166f, 480f)
                quadTo(166f, 440f, 141.5f, 410f)
                quadTo(117f, 380f, 80f, 373f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 373f)
                quadTo(843f, 380f, 818.5f, 410f)
                quadTo(794f, 440f, 794f, 480f)
                quadTo(794f, 520f, 818.5f, 549.5f)
                quadTo(843f, 579f, 880f, 587f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 631f)
                quadTo(782f, 605f, 758f, 566f)
                quadTo(734f, 527f, 734f, 480f)
                quadTo(734f, 433f, 758f, 394f)
                quadTo(782f, 355f, 820f, 329f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 329f)
                quadTo(179f, 355f, 202.5f, 394f)
                quadTo(226f, 433f, 226f, 480f)
                quadTo(226f, 527f, 202.5f, 566f)
                quadTo(179f, 605f, 140f, 631f)
                lineTo(140f, 740f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LocalActivity!!
    }

@Suppress("ObjectPropertyName")
private var _LocalActivity: ImageVector? = null
