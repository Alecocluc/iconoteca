package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled._60fps: ImageVector
    get() {
        if (__60fps != null) {
            return __60fps!!
        }
        __60fps = ImageVector.Builder(
            name = "_60fps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(372f, 200f)
                lineTo(372f, 280f)
                lineTo(160f, 280f)
                lineTo(160f, 418f)
                lineTo(415f, 418f)
                lineTo(415f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(160f, 680f)
                lineTo(335f, 680f)
                lineTo(335f, 498f)
                lineTo(160f, 498f)
                lineTo(160f, 680f)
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
        return __60fps!!
    }

@Suppress("ObjectPropertyName")
private var __60fps: ImageVector? = null
