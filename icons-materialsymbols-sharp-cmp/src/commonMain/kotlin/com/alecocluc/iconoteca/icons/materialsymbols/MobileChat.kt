package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileChat: ImageVector
    get() {
        if (_MobileChat != null) {
            return _MobileChat!!
        }
        _MobileChat = ImageVector.Builder(
            name = "MobileChat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(700f, 860f)
                lineTo(700f, 740f)
                lineTo(700f, 860f)
                close()
                moveTo(580f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 460f)
                lineTo(580f, 460f)
                lineTo(580f, 620f)
                close()
                moveTo(520f, 760f)
                lineTo(520f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 680f)
                lineTo(600f, 680f)
                lineTo(520f, 760f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(760f, 40f)
                lineTo(760f, 300f)
                lineTo(700f, 300f)
                lineTo(700f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(700f, 860f)
                lineTo(700f, 780f)
                lineTo(760f, 780f)
                lineTo(760f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(580f, 620f)
                lineTo(580f, 460f)
                lineTo(580f, 620f)
                close()
            }
        }.build()
        return _MobileChat!!
    }

@Suppress("ObjectPropertyName")
private var _MobileChat: ImageVector? = null
