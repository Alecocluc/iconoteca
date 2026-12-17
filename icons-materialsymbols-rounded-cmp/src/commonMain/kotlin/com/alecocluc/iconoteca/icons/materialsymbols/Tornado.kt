package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Tornado: ImageVector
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
                moveTo(144f, 120f)
                lineTo(816f, 120f)
                quadTo(851.25f, 120f, 868.13f, 150f)
                quadTo(885f, 180f, 868f, 210f)
                lineTo(532f, 790f)
                quadTo(514.6f, 820f, 479.8f, 820f)
                quadTo(445f, 820f, 428f, 790f)
                lineTo(92f, 210f)
                quadTo(75f, 180f, 91.88f, 150f)
                quadTo(108.75f, 120f, 144f, 120f)
                close()
                moveTo(144f, 180f)
                lineTo(231f, 330f)
                lineTo(729f, 330f)
                lineTo(816f, 180f)
                lineTo(144f, 180f)
                close()
                moveTo(266f, 390f)
                lineTo(347f, 530f)
                lineTo(613f, 530f)
                lineTo(694f, 390f)
                lineTo(266f, 390f)
                close()
                moveTo(382f, 590f)
                lineTo(480f, 760f)
                lineTo(578f, 590f)
                lineTo(382f, 590f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
