package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled._30fps: ImageVector
    get() {
        if (__30fps != null) {
            return __30fps!!
        }
        __30fps = ImageVector.Builder(
            name = "_30fps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 680f)
                lineTo(335f, 680f)
                lineTo(335f, 520f)
                lineTo(83f, 520f)
                lineTo(83f, 440f)
                lineTo(335f, 440f)
                lineTo(335f, 280f)
                lineTo(80f, 280f)
                lineTo(80f, 200f)
                lineTo(415f, 200f)
                lineTo(415f, 440f)
                lineTo(375f, 480f)
                lineTo(415f, 520f)
                lineTo(415f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(582f, 680f)
                lineTo(800f, 680f)
                lineTo(800f, 280f)
                lineTo(582f, 280f)
                lineTo(582f, 680f)
                close()
                moveTo(502f, 760f)
                lineTo(502f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(502f, 760f)
                close()
            }
        }.build()
        return __30fps!!
    }

@Suppress("ObjectPropertyName")
private var __30fps: ImageVector? = null
