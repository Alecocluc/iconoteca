package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 326f)
                lineTo(250f, 272f)
                quadTo(250f, 235f, 267.5f, 202.5f)
                quadTo(285f, 170f, 316f, 150f)
                lineTo(480f, 40f)
                lineTo(644f, 150f)
                quadTo(675f, 170f, 692.5f, 202.5f)
                quadTo(710f, 235f, 710f, 272f)
                lineTo(710f, 326f)
                lineTo(250f, 326f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 331f)
                quadTo(22f, 320f, 11f, 304f)
                quadTo(0f, 288f, 0f, 268f)
                quadTo(0f, 248f, 20.5f, 219f)
                quadTo(41f, 190f, 70f, 162f)
                quadTo(99f, 190f, 119.5f, 219f)
                quadTo(140f, 248f, 140f, 268f)
                quadTo(140f, 288f, 129f, 304f)
                quadTo(118f, 320f, 100f, 331f)
                lineTo(100f, 520f)
                lineTo(210f, 520f)
                lineTo(210f, 356f)
                lineTo(750f, 356f)
                lineTo(750f, 520f)
                lineTo(860f, 520f)
                lineTo(860f, 331f)
                quadTo(842f, 320f, 831f, 304f)
                quadTo(820f, 288f, 820f, 268f)
                quadTo(820f, 248f, 840.5f, 219f)
                quadTo(861f, 190f, 890f, 162f)
                quadTo(919f, 190f, 939.5f, 219f)
                quadTo(960f, 248f, 960f, 268f)
                quadTo(960f, 288f, 949f, 304f)
                quadTo(938f, 320f, 920f, 331f)
                lineTo(920f, 840f)
                lineTo(560f, 840f)
                lineTo(560f, 600f)
                lineTo(400f, 600f)
                lineTo(400f, 840f)
                lineTo(40f, 840f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
