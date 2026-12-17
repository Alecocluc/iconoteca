package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoneyRange: ImageVector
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
                lineTo(880f, 770.5f)
                lineTo(734f, 916f)
                lineTo(692f, 874f)
                lineTo(766f, 800f)
                lineTo(195f, 800f)
                lineTo(268f, 874f)
                lineTo(226f, 916f)
                close()
                moveTo(480.24f, 430f)
                quadTo(522f, 430f, 551f, 400.76f)
                quadTo(580f, 371.53f, 580f, 329.76f)
                quadTo(580f, 288f, 550.76f, 259f)
                quadTo(521.53f, 230f, 479.76f, 230f)
                quadTo(438f, 230f, 409f, 259.24f)
                quadTo(380f, 288.47f, 380f, 330.24f)
                quadTo(380f, 372f, 409.24f, 401f)
                quadTo(438.47f, 430f, 480.24f, 430f)
                close()
                moveTo(180f, 580f)
                quadTo(155.25f, 580f, 137.63f, 562.37f)
                quadTo(120f, 544.75f, 120f, 520f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804.75f, 80f, 822.38f, 97.62f)
                quadTo(840f, 115.25f, 840f, 140f)
                lineTo(840f, 520f)
                quadTo(840f, 544.75f, 822.38f, 562.37f)
                quadTo(804.75f, 580f, 780f, 580f)
                lineTo(180f, 580f)
                close()
                moveTo(180f, 520f)
                lineTo(280f, 520f)
                quadTo(280f, 478f, 251f, 449f)
                quadTo(222f, 420f, 180f, 420f)
                lineTo(180f, 520f)
                close()
                moveTo(680f, 520f)
                lineTo(780f, 520f)
                lineTo(780f, 420f)
                quadTo(738f, 420f, 709f, 449f)
                quadTo(680f, 478f, 680f, 520f)
                close()
                moveTo(780f, 240f)
                lineTo(780f, 140f)
                lineTo(680f, 140f)
                quadTo(680f, 182f, 709f, 211f)
                quadTo(738f, 240f, 780f, 240f)
                close()
                moveTo(180f, 240f)
                quadTo(222f, 240f, 251f, 211f)
                quadTo(280f, 182f, 280f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 240f)
                close()
            }
        }.build()
        return _MoneyRange!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyRange: ImageVector? = null
