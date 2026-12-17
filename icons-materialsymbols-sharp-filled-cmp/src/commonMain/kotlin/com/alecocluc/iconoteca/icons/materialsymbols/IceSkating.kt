package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.IceSkating: ImageVector
    get() {
        if (_IceSkating != null) {
            return _IceSkating!!
        }
        _IceSkating = ImageVector.Builder(
            name = "IceSkating",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(240f, 820f)
                lineTo(240f, 710f)
                lineTo(120f, 710f)
                lineTo(120f, 120f)
                lineTo(440f, 120f)
                lineTo(440f, 245f)
                lineTo(321f, 245f)
                lineTo(321f, 275f)
                lineTo(442f, 275f)
                lineTo(442f, 325f)
                lineTo(321f, 325f)
                lineTo(321f, 355f)
                lineTo(452f, 355f)
                quadTo(465f, 380f, 487.12f, 396.8f)
                quadTo(509.25f, 413.6f, 536f, 422f)
                lineTo(760f, 484f)
                lineTo(760f, 710f)
                lineTo(640f, 710f)
                lineTo(640f, 820f)
                lineTo(730f, 820f)
                quadTo(784.17f, 820f, 822.08f, 782.08f)
                quadTo(860f, 744.17f, 860f, 690f)
                lineTo(920f, 690f)
                quadTo(920f, 769f, 864.42f, 824.5f)
                quadTo(808.85f, 880f, 730f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 710f)
                lineTo(300f, 710f)
                lineTo(300f, 820f)
                close()
            }
        }.build()
        return _IceSkating!!
    }

@Suppress("ObjectPropertyName")
private var _IceSkating: ImageVector? = null
