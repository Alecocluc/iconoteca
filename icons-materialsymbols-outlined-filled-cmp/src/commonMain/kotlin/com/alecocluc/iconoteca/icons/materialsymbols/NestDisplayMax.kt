package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestDisplayMax: ImageVector
    get() {
        if (_NestDisplayMax != null) {
            return _NestDisplayMax!!
        }
        _NestDisplayMax = ImageVector.Builder(
            name = "NestDisplayMax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501.5f, 381.5f)
                quadTo(510f, 373f, 510f, 360f)
                quadTo(510f, 347f, 501.5f, 338.5f)
                quadTo(493f, 330f, 480f, 330f)
                quadTo(467f, 330f, 458.5f, 338.5f)
                quadTo(450f, 347f, 450f, 360f)
                quadTo(450f, 373f, 458.5f, 381.5f)
                quadTo(467f, 390f, 480f, 390f)
                quadTo(493f, 390f, 501.5f, 381.5f)
                close()
                moveTo(480f, 760f)
                quadTo(381f, 760f, 310.5f, 746.5f)
                quadTo(240f, 733f, 240f, 714f)
                lineTo(240f, 680f)
                lineTo(145f, 680f)
                quadTo(119f, 680f, 101f, 660.5f)
                quadTo(83f, 641f, 85f, 615f)
                lineTo(116f, 255f)
                quadTo(118f, 232f, 135f, 216f)
                quadTo(152f, 200f, 175f, 200f)
                lineTo(785f, 200f)
                quadTo(808f, 200f, 825f, 216f)
                quadTo(842f, 232f, 844f, 255f)
                lineTo(875f, 615f)
                quadTo(877f, 641f, 859f, 660.5f)
                quadTo(841f, 680f, 815f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 714f)
                quadTo(720f, 733f, 649.5f, 746.5f)
                quadTo(579f, 760f, 480f, 760f)
                close()
            }
        }.build()
        return _NestDisplayMax!!
    }

@Suppress("ObjectPropertyName")
private var _NestDisplayMax: ImageVector? = null
