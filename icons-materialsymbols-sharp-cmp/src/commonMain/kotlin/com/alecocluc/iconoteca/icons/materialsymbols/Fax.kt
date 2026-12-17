package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Fax: ImageVector
    get() {
        if (_Fax != null) {
            return _Fax!!
        }
        _Fax = ImageVector.Builder(
            name = "Fax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 320f)
                lineTo(320f, 320f)
                lineTo(320f, 360f)
                lineTo(320f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 800f)
                lineTo(320f, 800f)
                lineTo(320f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(260f, 780f)
                lineTo(260f, 380f)
                lineTo(140f, 380f)
                lineTo(140f, 780f)
                close()
                moveTo(380f, 360f)
                lineTo(660f, 360f)
                lineTo(660f, 220f)
                lineTo(380f, 220f)
                lineTo(380f, 360f)
                close()
                moveTo(320f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 420f)
                lineTo(320f, 420f)
                lineTo(320f, 740f)
                close()
                moveTo(380f, 680f)
                lineTo(520f, 680f)
                lineTo(520f, 480f)
                lineTo(380f, 480f)
                lineTo(380f, 680f)
                close()
                moveTo(320f, 740f)
                lineTo(320f, 420f)
                lineTo(320f, 740f)
                close()
                moveTo(560f, 560f)
                lineTo(640f, 560f)
                lineTo(640f, 480f)
                lineTo(560f, 480f)
                lineTo(560f, 560f)
                close()
                moveTo(680f, 560f)
                lineTo(760f, 560f)
                lineTo(760f, 480f)
                lineTo(680f, 480f)
                lineTo(680f, 560f)
                close()
                moveTo(560f, 680f)
                lineTo(640f, 680f)
                lineTo(640f, 600f)
                lineTo(560f, 600f)
                lineTo(560f, 680f)
                close()
                moveTo(680f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 600f)
                lineTo(680f, 600f)
                lineTo(680f, 680f)
                close()
            }
        }.build()
        return _Fax!!
    }

@Suppress("ObjectPropertyName")
private var _Fax: ImageVector? = null
