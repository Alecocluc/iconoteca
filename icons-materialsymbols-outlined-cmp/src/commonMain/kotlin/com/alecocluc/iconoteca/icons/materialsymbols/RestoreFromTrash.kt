package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RestoreFromTrash: ImageVector
    get() {
        if (_RestoreFromTrash != null) {
            return _RestoreFromTrash!!
        }
        _RestoreFromTrash = ImageVector.Builder(
            name = "RestoreFromTrash",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 621f)
                lineTo(510f, 621f)
                lineTo(510f, 425f)
                lineTo(590f, 510f)
                lineTo(633f, 467f)
                lineTo(480f, 313f)
                lineTo(327f, 467f)
                lineTo(370f, 510f)
                lineTo(450f, 425f)
                lineTo(450f, 621f)
                close()
                moveTo(261f, 840f)
                quadTo(237f, 840f, 219f, 822f)
                quadTo(201f, 804f, 201f, 780f)
                lineTo(201f, 210f)
                lineTo(160f, 210f)
                lineTo(160f, 150f)
                lineTo(348f, 150f)
                lineTo(348f, 120f)
                lineTo(612f, 120f)
                lineTo(612f, 150f)
                lineTo(800f, 150f)
                lineTo(800f, 210f)
                lineTo(759f, 210f)
                lineTo(759f, 780f)
                quadTo(759f, 804f, 741f, 822f)
                quadTo(723f, 840f, 699f, 840f)
                lineTo(261f, 840f)
                close()
                moveTo(699f, 210f)
                lineTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(699f, 780f)
                lineTo(699f, 210f)
                close()
                moveTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(261f, 210f)
                close()
            }
        }.build()
        return _RestoreFromTrash!!
    }

@Suppress("ObjectPropertyName")
private var _RestoreFromTrash: ImageVector? = null
