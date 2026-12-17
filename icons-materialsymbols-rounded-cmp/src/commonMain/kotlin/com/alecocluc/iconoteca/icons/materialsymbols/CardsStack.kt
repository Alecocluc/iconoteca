package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CardsStack: ImageVector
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
                moveTo(280f, 604f)
                lineTo(820f, 604f)
                lineTo(820f, 180f)
                lineTo(280f, 180f)
                lineTo(280f, 604f)
                close()
                moveTo(280f, 604f)
                lineTo(280f, 180f)
                lineTo(280f, 604f)
                close()
                moveTo(226f, 782f)
                close()
                moveTo(680f, 352f)
                quadTo(692f, 352f, 701f, 343.37f)
                quadTo(710f, 334.75f, 710f, 322f)
                quadTo(710f, 310f, 701f, 301f)
                quadTo(692f, 292f, 680f, 292f)
                lineTo(419f, 292f)
                quadTo(407f, 292f, 398.5f, 301f)
                quadTo(390f, 310f, 390f, 322.5f)
                quadTo(390f, 335f, 398.63f, 343.5f)
                quadTo(407.25f, 352f, 420f, 352f)
                lineTo(680f, 352f)
                close()
                moveTo(559f, 492f)
                quadTo(571f, 492f, 580f, 483.37f)
                quadTo(589f, 474.75f, 589f, 462f)
                quadTo(589f, 450f, 580f, 441f)
                quadTo(571f, 432f, 559f, 432f)
                lineTo(419f, 432f)
                quadTo(407f, 432f, 398.5f, 441f)
                quadTo(390f, 450f, 390f, 462.5f)
                quadTo(390f, 475f, 398.63f, 483.5f)
                quadTo(407.25f, 492f, 420f, 492f)
                lineTo(559f, 492f)
                close()
                moveTo(232f, 842f)
                quadTo(208f, 845f, 188.39f, 829.93f)
                quadTo(168.77f, 814.86f, 165f, 790f)
                lineTo(103f, 341f)
                quadTo(101f, 329f, 109f, 319f)
                quadTo(117f, 309f, 129f, 307f)
                quadTo(141f, 306f, 150.5f, 313.5f)
                quadTo(160f, 321f, 162f, 333f)
                lineTo(226f, 782f)
                lineTo(546.92f, 743.38f)
                lineTo(739f, 720f)
                quadTo(751f, 718f, 760.5f, 725.5f)
                quadTo(770f, 733f, 772f, 746f)
                quadTo(774f, 758f, 766.5f, 768f)
                quadTo(759f, 778f, 746f, 780f)
                lineTo(232f, 842f)
                close()
            }
        }.build()
        return _CardsStack!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStack: ImageVector? = null
