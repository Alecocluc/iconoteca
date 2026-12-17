package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Tonality: ImageVector
    get() {
        if (_Tonality != null) {
            return _Tonality!!
        }
        _Tonality = ImageVector.Builder(
            name = "Tonality",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(450f, 819f)
                lineTo(450f, 141f)
                quadTo(318f, 155f, 229f, 251.5f)
                quadTo(140f, 348f, 140f, 480f)
                quadTo(140f, 612f, 229f, 708f)
                quadTo(318f, 804f, 450f, 819f)
                close()
                moveTo(510f, 819f)
                quadTo(548f, 815f, 584f, 803f)
                quadTo(620f, 791f, 654f, 772f)
                lineTo(510f, 772f)
                lineTo(510f, 819f)
                close()
                moveTo(510f, 712f)
                lineTo(729f, 712f)
                quadTo(743f, 695f, 756.5f, 678f)
                quadTo(770f, 661f, 781f, 641f)
                lineTo(510f, 641f)
                lineTo(510f, 712f)
                close()
                moveTo(510f, 581f)
                lineTo(804f, 581f)
                quadTo(812f, 564f, 814f, 546f)
                quadTo(816f, 528f, 817f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 581f)
                close()
                moveTo(510f, 450f)
                lineTo(817f, 450f)
                quadTo(816f, 432f, 814f, 414f)
                quadTo(812f, 396f, 804f, 379f)
                lineTo(510f, 379f)
                lineTo(510f, 450f)
                close()
                moveTo(510f, 319f)
                lineTo(781f, 319f)
                quadTo(771f, 299f, 757f, 282f)
                lineTo(729f, 248f)
                lineTo(510f, 248f)
                lineTo(510f, 319f)
                close()
                moveTo(510f, 188f)
                lineTo(654f, 188f)
                quadTo(620f, 169f, 584f, 156.5f)
                quadTo(548f, 144f, 510f, 141f)
                lineTo(510f, 188f)
                close()
                moveTo(450f, 480f)
                close()
            }
        }.build()
        return _Tonality!!
    }

@Suppress("ObjectPropertyName")
private var _Tonality: ImageVector? = null
