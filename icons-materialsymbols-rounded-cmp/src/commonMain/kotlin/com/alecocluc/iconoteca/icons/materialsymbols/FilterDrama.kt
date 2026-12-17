package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FilterDrama: ImageVector
    get() {
        if (_FilterDrama != null) {
            return _FilterDrama!!
        }
        _FilterDrama = ImageVector.Builder(
            name = "FilterDrama",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 508f, 90.5f, 451.5f)
                quadTo(141f, 395f, 217f, 381f)
                quadTo(235f, 287f, 309.5f, 223.5f)
                quadTo(384f, 160f, 481f, 160f)
                quadTo(592f, 160f, 670f, 241.5f)
                quadTo(748f, 323f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(823f, 462f, 871.5f, 510.5f)
                quadTo(920f, 559f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(251f, 800f)
                close()
                moveTo(251f, 740f)
                lineTo(751f, 740f)
                quadTo(796f, 740f, 828f, 708f)
                quadTo(860f, 676f, 860f, 631f)
                quadTo(860f, 586f, 828f, 554f)
                quadTo(796f, 522f, 751f, 522f)
                lineTo(688f, 522f)
                lineTo(688f, 438f)
                quadTo(688f, 350f, 628.5f, 285f)
                quadTo(569f, 220f, 481f, 220f)
                quadTo(411f, 220f, 352f, 263.5f)
                quadTo(293f, 307f, 275f, 380f)
                quadTo(347f, 390f, 397f, 434f)
                quadTo(447f, 478f, 457f, 548f)
                quadTo(459f, 561f, 450f, 570.5f)
                quadTo(441f, 580f, 427f, 580f)
                quadTo(416f, 580f, 407f, 572f)
                quadTo(398f, 564f, 396f, 552f)
                quadTo(386f, 500f, 345f, 469f)
                quadTo(304f, 438f, 248f, 438f)
                quadTo(185f, 438f, 142.5f, 482f)
                quadTo(100f, 526f, 100f, 589f)
                quadTo(100f, 652f, 144f, 696f)
                quadTo(188f, 740f, 251f, 740f)
                close()
            }
        }.build()
        return _FilterDrama!!
    }

@Suppress("ObjectPropertyName")
private var _FilterDrama: ImageVector? = null
