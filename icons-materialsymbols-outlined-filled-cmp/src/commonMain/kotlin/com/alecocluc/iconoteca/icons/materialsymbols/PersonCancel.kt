package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PersonCancel: ImageVector
    get() {
        if (_PersonCancel != null) {
            return _PersonCancel!!
        }
        _PersonCancel = ImageVector.Builder(
            name = "PersonCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(696f, 506f)
                lineTo(654f, 464f)
                lineTo(737f, 380f)
                lineTo(654f, 297f)
                lineTo(696f, 255f)
                lineTo(780f, 338f)
                lineTo(863f, 255f)
                lineTo(905f, 297f)
                lineTo(822f, 380f)
                lineTo(905f, 464f)
                lineTo(863f, 506f)
                lineTo(780f, 423f)
                lineTo(696f, 506f)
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
                moveTo(40f, 800f)
                lineTo(40f, 706f)
                quadTo(40f, 671f, 57.5f, 642.5f)
                quadTo(75f, 614f, 108f, 600f)
                quadTo(183f, 567f, 241.5f, 553.5f)
                quadTo(300f, 540f, 360f, 540f)
                quadTo(420f, 540f, 478f, 553.5f)
                quadTo(536f, 567f, 611f, 600f)
                quadTo(644f, 615f, 662f, 643f)
                quadTo(680f, 671f, 680f, 706f)
                lineTo(680f, 800f)
                lineTo(40f, 800f)
                close()
            }
        }.build()
        return _PersonCancel!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCancel: ImageVector? = null
