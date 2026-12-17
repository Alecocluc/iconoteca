package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CardsStack: ImageVector
    get() {
        if (_CardsStack != null) {
            return _CardsStack!!
        }
        _CardsStack = ImageVector.Builder(
            name = "CardsStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 352f)
                lineTo(680f, 352f)
                quadTo(692f, 352f, 701f, 343.5f)
                quadTo(710f, 335f, 710f, 322f)
                quadTo(710f, 310f, 701f, 301f)
                quadTo(692f, 292f, 680f, 292f)
                lineTo(419f, 292f)
                quadTo(407f, 292f, 398.5f, 301f)
                quadTo(390f, 310f, 390f, 322f)
                quadTo(390f, 335f, 398.5f, 343.5f)
                quadTo(407f, 352f, 420f, 352f)
                close()
                moveTo(420f, 492f)
                lineTo(559f, 492f)
                quadTo(571f, 492f, 580f, 483.5f)
                quadTo(589f, 475f, 589f, 462f)
                quadTo(589f, 450f, 580f, 441f)
                quadTo(571f, 432f, 559f, 432f)
                lineTo(419f, 432f)
                quadTo(407f, 432f, 398.5f, 441f)
                quadTo(390f, 450f, 390f, 462f)
                quadTo(390f, 475f, 398.5f, 483.5f)
                quadTo(407f, 492f, 420f, 492f)
                close()
                moveTo(232f, 842f)
                quadTo(208f, 845f, 188.5f, 830f)
                quadTo(169f, 815f, 165f, 790f)
                lineTo(107f, 370f)
                quadTo(104f, 346f, 119f, 326.5f)
                quadTo(134f, 307f, 158f, 304f)
                lineTo(158f, 605f)
                quadTo(158f, 655f, 193f, 690f)
                quadTo(228f, 725f, 278f, 725f)
                lineTo(768f, 725f)
                quadTo(768f, 748f, 753.5f, 764f)
                quadTo(739f, 780f, 716f, 783f)
                lineTo(232f, 842f)
                close()
                moveTo(280f, 664f)
                quadTo(256f, 664f, 238f, 646f)
                quadTo(220f, 628f, 220f, 604f)
                lineTo(220f, 180f)
                quadTo(220f, 156f, 238f, 138f)
                quadTo(256f, 120f, 280f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 604f)
                quadTo(880f, 628f, 862f, 646f)
                quadTo(844f, 664f, 820f, 664f)
                lineTo(280f, 664f)
                close()
            }
        }.build()
        return _CardsStack!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStack: ImageVector? = null
