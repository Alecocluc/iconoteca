package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Procedure: ImageVector
    get() {
        if (_Procedure != null) {
            return _Procedure!!
        }
        _Procedure = ImageVector.Builder(
            name = "Procedure",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(760f, 440f)
                quadTo(722f, 440f, 679f, 418.5f)
                quadTo(636f, 397f, 599f, 359f)
                quadTo(562f, 321f, 540.5f, 278f)
                quadTo(519f, 235f, 519f, 199f)
                quadTo(519f, 182f, 524f, 167.5f)
                quadTo(529f, 153f, 539f, 143f)
                quadTo(565f, 117f, 644.5f, 97.5f)
                quadTo(724f, 78f, 794f, 81f)
                quadTo(818f, 82f, 835f, 86.5f)
                quadTo(852f, 91f, 860f, 99f)
                quadTo(867f, 106f, 871f, 120.5f)
                quadTo(875f, 135f, 877f, 157f)
                quadTo(882f, 227f, 863f, 310f)
                quadTo(844f, 393f, 818f, 419f)
                quadTo(808f, 429f, 792.5f, 434.5f)
                quadTo(777f, 440f, 760f, 440f)
                close()
                moveTo(803f, 297f)
                quadTo(811f, 265f, 815f, 226.5f)
                quadTo(819f, 188f, 820f, 141f)
                quadTo(772f, 139f, 732f, 143f)
                quadTo(692f, 147f, 657f, 157f)
                quadTo(680f, 171f, 701f, 186.5f)
                quadTo(722f, 202f, 740f, 218f)
                quadTo(762f, 238f, 777.5f, 257.5f)
                quadTo(793f, 277f, 803f, 297f)
                close()
                moveTo(771f, 381f)
                quadTo(767f, 350f, 749.5f, 322f)
                quadTo(732f, 294f, 696f, 262f)
                quadTo(660f, 230f, 631.5f, 212f)
                quadTo(603f, 194f, 580f, 189f)
                quadTo(582f, 221f, 599.5f, 257f)
                quadTo(617f, 293f, 641f, 317f)
                quadTo(671f, 347f, 702f, 362.5f)
                quadTo(733f, 378f, 771f, 381f)
                close()
                moveTo(852f, 734f)
                lineTo(668f, 550f)
                lineTo(268f, 550f)
                lineTo(66f, 348f)
                lineTo(108f, 306f)
                lineTo(292f, 490f)
                lineTo(692f, 490f)
                lineTo(894f, 692f)
                lineTo(852f, 734f)
                close()
                moveTo(330f, 870f)
                lineTo(330f, 710f)
                quadTo(330f, 685f, 347.5f, 667.5f)
                quadTo(365f, 650f, 390f, 650f)
                lineTo(570f, 650f)
                quadTo(595f, 650f, 612.5f, 667.5f)
                quadTo(630f, 685f, 630f, 710f)
                lineTo(630f, 870f)
                lineTo(330f, 870f)
                close()
            }
        }.build()
        return _Procedure!!
    }

@Suppress("ObjectPropertyName")
private var _Procedure: ImageVector? = null
