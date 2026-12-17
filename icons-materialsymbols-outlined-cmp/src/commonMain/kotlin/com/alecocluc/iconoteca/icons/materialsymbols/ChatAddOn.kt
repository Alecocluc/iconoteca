package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChatAddOn: ImageVector
    get() {
        if (_ChatAddOn != null) {
            return _ChatAddOn!!
        }
        _ChatAddOn = ImageVector.Builder(
            name = "ChatAddOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(700f, 120f)
                quadTo(724.75f, 120f, 742.38f, 137.62f)
                quadTo(760f, 155.25f, 760f, 180f)
                lineTo(760f, 403f)
                quadTo(750f, 401f, 740f, 400.5f)
                quadTo(730f, 400f, 720f, 400f)
                quadTo(715f, 400f, 710f, 400.17f)
                quadTo(705f, 400.33f, 700f, 401f)
                lineTo(700f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                lineTo(481f, 620f)
                quadTo(480.33f, 625f, 480.17f, 630f)
                quadTo(480f, 635f, 480f, 640f)
                quadTo(480f, 650f, 480.5f, 660f)
                quadTo(481f, 670f, 483f, 680f)
                lineTo(240f, 680f)
                lineTo(120f, 800f)
                close()
                moveTo(280f, 340f)
                lineTo(600f, 340f)
                lineTo(600f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                close()
                moveTo(280f, 510f)
                lineTo(480f, 510f)
                lineTo(480f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                close()
                moveTo(690f, 790f)
                lineTo(690f, 670f)
                lineTo(570f, 670f)
                lineTo(570f, 610f)
                lineTo(690f, 610f)
                lineTo(690f, 490f)
                lineTo(750f, 490f)
                lineTo(750f, 610f)
                lineTo(870f, 610f)
                lineTo(870f, 670f)
                lineTo(750f, 670f)
                lineTo(750f, 790f)
                lineTo(690f, 790f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                close()
            }
        }.build()
        return _ChatAddOn!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAddOn: ImageVector? = null
