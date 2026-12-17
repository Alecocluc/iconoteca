package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookmarkStacks: ImageVector
    get() {
        if (_BookmarkStacks != null) {
            return _BookmarkStacks!!
        }
        _BookmarkStacks = ImageVector.Builder(
            name = "BookmarkStacks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 715f)
                lineTo(65f, 493f)
                lineTo(128f, 459f)
                lineTo(480f, 647f)
                lineTo(833f, 459f)
                lineTo(896f, 493f)
                lineTo(480f, 715f)
                close()
                moveTo(480f, 880f)
                lineTo(65f, 658f)
                lineTo(128f, 624f)
                lineTo(480f, 812f)
                lineTo(833f, 624f)
                lineTo(896f, 658f)
                lineTo(480f, 880f)
                close()
                moveTo(480f, 550f)
                lineTo(41f, 315f)
                lineTo(480f, 80f)
                lineTo(512f, 97f)
                lineTo(510f, 285f)
                lineTo(864f, 285f)
                lineTo(920f, 315f)
                lineTo(480f, 550f)
                close()
                moveTo(480f, 481f)
                lineTo(739f, 345f)
                lineTo(450f, 345f)
                lineTo(450f, 165f)
                lineTo(166f, 315f)
                lineTo(480f, 481f)
                close()
                moveTo(450f, 345f)
                close()
            }
        }.build()
        return _BookmarkStacks!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkStacks: ImageVector? = null
