package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.E911Emergency: ImageVector
    get() {
        if (_E911Emergency != null) {
            return _E911Emergency!!
        }
        _E911Emergency = ImageVector.Builder(
            name = "E911Emergency",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 800f)
                lineTo(210f, 740f)
                lineTo(271f, 740f)
                lineTo(355f, 463f)
                quadTo(361f, 444f, 376.5f, 432f)
                quadTo(392f, 420f, 412f, 420f)
                lineTo(548f, 420f)
                quadTo(568f, 420f, 583.5f, 432f)
                quadTo(599f, 444f, 605f, 463f)
                lineTo(689f, 740f)
                lineTo(750f, 740f)
                lineTo(750f, 800f)
                lineTo(210f, 800f)
                close()
                moveTo(335f, 740f)
                lineTo(625f, 740f)
                lineTo(547f, 480f)
                lineTo(413f, 480f)
                lineTo(335f, 740f)
                close()
                moveTo(450f, 300f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 300f)
                lineTo(450f, 300f)
                close()
                moveTo(685f, 398f)
                lineTo(642f, 355f)
                lineTo(770f, 228f)
                lineTo(812f, 270f)
                lineTo(685f, 398f)
                close()
                moveTo(740f, 590f)
                lineTo(740f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 590f)
                lineTo(740f, 590f)
                close()
                moveTo(275f, 398f)
                lineTo(148f, 270f)
                lineTo(190f, 228f)
                lineTo(318f, 355f)
                lineTo(275f, 398f)
                close()
                moveTo(40f, 590f)
                lineTo(40f, 530f)
                lineTo(220f, 530f)
                lineTo(220f, 590f)
                lineTo(40f, 590f)
                close()
                moveTo(480f, 740f)
                close()
            }
        }.build()
        return _E911Emergency!!
    }

@Suppress("ObjectPropertyName")
private var _E911Emergency: ImageVector? = null
