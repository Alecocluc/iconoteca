package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Wash: ImageVector
    get() {
        if (_Wash != null) {
            return _Wash!!
        }
        _Wash = ImageVector.Builder(
            name = "Wash",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(760f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 453f)
                lineTo(454f, 212f)
                lineTo(508f, 266f)
                lineTo(424f, 400f)
                lineTo(800f, 400f)
                lineTo(800f, 460f)
                lineTo(480f, 460f)
                lineTo(480f, 540f)
                lineTo(880f, 540f)
                lineTo(880f, 600f)
                lineTo(480f, 600f)
                lineTo(480f, 680f)
                lineTo(840f, 680f)
                lineTo(840f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                close()
                moveTo(647.5f, 272.5f)
                quadTo(620f, 245f, 620f, 210f)
                quadTo(620f, 176f, 641f, 136.5f)
                quadTo(662f, 97f, 710f, 37f)
                quadTo(758f, 97f, 779f, 136.5f)
                quadTo(800f, 176f, 800f, 210f)
                quadTo(800f, 245f, 772.5f, 272.5f)
                quadTo(745f, 300f, 710f, 300f)
                quadTo(675f, 300f, 647.5f, 272.5f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
