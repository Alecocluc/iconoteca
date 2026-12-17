package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ClearDay: ImageVector
    get() {
        if (_ClearDay != null) {
            return _ClearDay!!
        }
        _ClearDay = ImageVector.Builder(
            name = "ClearDay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 190f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 190f)
                lineTo(450f, 190f)
                close()
                moveTo(706f, 296f)
                lineTo(664f, 254f)
                lineTo(770f, 147f)
                lineTo(812f, 190f)
                lineTo(706f, 296f)
                close()
                moveTo(770f, 510f)
                lineTo(770f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(770f, 510f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 770f)
                lineTo(510f, 770f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(253f, 295f)
                lineTo(148f, 190f)
                lineTo(190f, 148f)
                lineTo(296f, 254f)
                lineTo(253f, 295f)
                close()
                moveTo(771f, 812f)
                lineTo(664f, 706f)
                lineTo(705f, 665f)
                lineTo(813f, 769f)
                lineTo(771f, 812f)
                close()
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(190f, 450f)
                lineTo(190f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(191f, 812f)
                lineTo(148f, 770f)
                lineTo(253f, 665f)
                lineTo(275f, 685f)
                lineTo(297f, 706f)
                lineTo(191f, 812f)
                close()
                moveTo(310f, 650f)
                quadTo(240f, 580f, 240f, 480f)
                quadTo(240f, 380f, 310f, 310f)
                quadTo(380f, 240f, 480f, 240f)
                quadTo(580f, 240f, 650f, 310f)
                quadTo(720f, 380f, 720f, 480f)
                quadTo(720f, 580f, 650f, 650f)
                quadTo(580f, 720f, 480f, 720f)
                quadTo(380f, 720f, 310f, 650f)
                close()
                moveTo(607.5f, 607.5f)
                quadTo(660f, 555f, 660f, 480f)
                quadTo(660f, 405f, 607.5f, 352.5f)
                quadTo(555f, 300f, 480f, 300f)
                quadTo(405f, 300f, 352.5f, 352.5f)
                quadTo(300f, 405f, 300f, 480f)
                quadTo(300f, 555f, 352.5f, 607.5f)
                quadTo(405f, 660f, 480f, 660f)
                quadTo(555f, 660f, 607.5f, 607.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ClearDay!!
    }

@Suppress("ObjectPropertyName")
private var _ClearDay: ImageVector? = null
