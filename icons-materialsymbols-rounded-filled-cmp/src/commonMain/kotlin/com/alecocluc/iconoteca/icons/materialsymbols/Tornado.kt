package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 210f)
                lineTo(162f, 330f)
                lineTo(798f, 330f)
                lineTo(868f, 210f)
                quadTo(885f, 180f, 868f, 150f)
                quadTo(851f, 120f, 816f, 120f)
                lineTo(144f, 120f)
                quadTo(109f, 120f, 92f, 150f)
                quadTo(75f, 180f, 92f, 210f)
                close()
                moveTo(196f, 390f)
                lineTo(277f, 530f)
                lineTo(683f, 530f)
                lineTo(764f, 390f)
                lineTo(196f, 390f)
                close()
                moveTo(312f, 590f)
                lineTo(428f, 790f)
                quadTo(445f, 820f, 480f, 820f)
                quadTo(515f, 820f, 532f, 790f)
                lineTo(648f, 590f)
                lineTo(312f, 590f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
