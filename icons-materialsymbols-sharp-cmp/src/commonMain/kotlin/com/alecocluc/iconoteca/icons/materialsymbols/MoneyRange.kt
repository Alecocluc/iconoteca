package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MoneyRange: ImageVector
    get() {
        if (_MoneyRange != null) {
            return _MoneyRange!!
        }
        _MoneyRange = ImageVector.Builder(
            name = "MoneyRange",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 916f)
                lineTo(80f, 770f)
                lineTo(226f, 625f)
                lineTo(268f, 667f)
                lineTo(195f, 740f)
                lineTo(764f, 740f)
                lineTo(692f, 667f)
                lineTo(735f, 625f)
                lineTo(880f, 770f)
                lineTo(734f, 916f)
                lineTo(692f, 874f)
                lineTo(766f, 800f)
                lineTo(195f, 800f)
                lineTo(268f, 874f)
                lineTo(226f, 916f)
                close()
                moveTo(480f, 430f)
                quadTo(438f, 430f, 409f, 401f)
                quadTo(380f, 372f, 380f, 330f)
                quadTo(380f, 288f, 409f, 259f)
                quadTo(438f, 230f, 480f, 230f)
                quadTo(522f, 230f, 551f, 259f)
                quadTo(580f, 288f, 580f, 330f)
                quadTo(580f, 372f, 551f, 401f)
                quadTo(522f, 430f, 480f, 430f)
                close()
                moveTo(120f, 580f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 580f)
                lineTo(120f, 580f)
                close()
                moveTo(280f, 520f)
                lineTo(680f, 520f)
                quadTo(680f, 478f, 709f, 449f)
                quadTo(738f, 420f, 780f, 420f)
                lineTo(780f, 240f)
                quadTo(738f, 240f, 709f, 211f)
                quadTo(680f, 182f, 680f, 140f)
                lineTo(280f, 140f)
                quadTo(280f, 182f, 251f, 211f)
                quadTo(222f, 240f, 180f, 240f)
                lineTo(180f, 420f)
                quadTo(222f, 420f, 251f, 449f)
                quadTo(280f, 478f, 280f, 520f)
                close()
                moveTo(180f, 520f)
                lineTo(180f, 140f)
                lineTo(180f, 520f)
                close()
            }
        }.build()
        return _MoneyRange!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyRange: ImageVector? = null
