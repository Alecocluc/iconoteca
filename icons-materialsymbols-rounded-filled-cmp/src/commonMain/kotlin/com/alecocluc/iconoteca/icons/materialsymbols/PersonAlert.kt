package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonAlert: ImageVector
    get() {
        if (_PersonAlert != null) {
            return _PersonAlert!!
        }
        _PersonAlert = ImageVector.Builder(
            name = "PersonAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(778.5f, 421.5f)
                quadTo(770f, 413f, 770f, 400f)
                quadTo(770f, 387f, 778.5f, 378.5f)
                quadTo(787f, 370f, 800f, 370f)
                quadTo(813f, 370f, 821.5f, 378.5f)
                quadTo(830f, 387f, 830f, 400f)
                quadTo(830f, 413f, 821.5f, 421.5f)
                quadTo(813f, 430f, 800f, 430f)
                quadTo(787f, 430f, 778.5f, 421.5f)
                close()
                moveTo(778.5f, 301.5f)
                quadTo(770f, 293f, 770f, 280f)
                lineTo(770f, 160f)
                quadTo(770f, 147f, 778.5f, 138.5f)
                quadTo(787f, 130f, 800f, 130f)
                quadTo(813f, 130f, 821.5f, 138.5f)
                quadTo(830f, 147f, 830f, 160f)
                lineTo(830f, 280f)
                quadTo(830f, 293f, 821.5f, 301.5f)
                quadTo(813f, 310f, 800f, 310f)
                quadTo(787f, 310f, 778.5f, 301.5f)
                close()
                moveTo(252f, 437f)
                quadTo(210f, 395f, 210f, 329f)
                quadTo(210f, 263f, 252f, 221f)
                quadTo(294f, 179f, 360f, 179f)
                quadTo(426f, 179f, 468f, 221f)
                quadTo(510f, 263f, 510f, 329f)
                quadTo(510f, 395f, 468f, 437f)
                quadTo(426f, 479f, 360f, 479f)
                quadTo(294f, 479f, 252f, 437f)
                close()
                moveTo(40f, 740f)
                lineTo(40f, 706f)
                quadTo(40f, 671f, 57.5f, 642.5f)
                quadTo(75f, 614f, 108f, 600f)
                quadTo(183f, 567f, 241.5f, 553.5f)
                quadTo(300f, 540f, 360f, 540f)
                quadTo(420f, 540f, 478f, 553.5f)
                quadTo(536f, 567f, 611f, 600f)
                quadTo(644f, 615f, 662f, 643f)
                quadTo(680f, 671f, 680f, 706f)
                lineTo(680f, 740f)
                quadTo(680f, 765f, 662.5f, 782.5f)
                quadTo(645f, 800f, 620f, 800f)
                lineTo(100f, 800f)
                quadTo(75f, 800f, 57.5f, 782.5f)
                quadTo(40f, 765f, 40f, 740f)
                close()
            }
        }.build()
        return _PersonAlert!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert: ImageVector? = null
