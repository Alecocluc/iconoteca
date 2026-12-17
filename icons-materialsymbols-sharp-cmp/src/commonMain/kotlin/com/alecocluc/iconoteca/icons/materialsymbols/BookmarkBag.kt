package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BookmarkBag: ImageVector
    get() {
        if (_BookmarkBag != null) {
            return _BookmarkBag!!
        }
        _BookmarkBag = ImageVector.Builder(
            name = "BookmarkBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 570f)
                lineTo(390f, 570f)
                lineTo(390f, 610f)
                lineTo(450f, 610f)
                lineTo(450f, 570f)
                lineTo(510f, 570f)
                lineTo(510f, 610f)
                lineTo(570f, 610f)
                lineTo(570f, 570f)
                lineTo(610f, 570f)
                lineTo(610f, 320f)
                lineTo(550f, 320f)
                lineTo(550f, 230f)
                lineTo(410f, 230f)
                lineTo(410f, 320f)
                lineTo(350f, 320f)
                lineTo(350f, 570f)
                close()
                moveTo(450f, 320f)
                lineTo(450f, 270f)
                lineTo(510f, 270f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 115f)
                lineTo(760f, 115f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
                moveTo(260f, 749f)
                lineTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                close()
                moveTo(260f, 175f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                close()
            }
        }.build()
        return _BookmarkBag!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkBag: ImageVector? = null
