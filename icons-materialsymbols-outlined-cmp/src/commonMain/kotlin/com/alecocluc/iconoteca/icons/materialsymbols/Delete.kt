package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Delete: ImageVector
    get() {
        if (_Delete != null) {
            return _Delete!!
        }
        _Delete = ImageVector.Builder(
            name = "Delete",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 840f)
                quadTo(236.25f, 840f, 218.63f, 822.37f)
                quadTo(201f, 804.75f, 201f, 780f)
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
                moveTo(367f, 694f)
                lineTo(427f, 694f)
                lineTo(427f, 295f)
                lineTo(367f, 295f)
                lineTo(367f, 694f)
                close()
                moveTo(533f, 694f)
                lineTo(593f, 694f)
                lineTo(593f, 295f)
                lineTo(533f, 295f)
                lineTo(533f, 694f)
                close()
                moveTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(261f, 210f)
                close()
            }
        }.build()
        return _Delete!!
    }

@Suppress("ObjectPropertyName")
private var _Delete: ImageVector? = null
