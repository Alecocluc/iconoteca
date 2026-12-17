package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Tv: ImageVector
    get() {
        if (_Tv != null) {
            return _Tv!!
        }
        _Tv = ImageVector.Builder(
            name = "Tv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 823f, 621.5f, 831.5f)
                quadTo(613f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347f, 840f, 338.5f, 831.5f)
                quadTo(330f, 823f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
            }
        }.build()
        return _Tv!!
    }

@Suppress("ObjectPropertyName")
private var _Tv: ImageVector? = null
