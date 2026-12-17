package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AddCard: ImageVector
    get() {
        if (_AddCard != null) {
            return _AddCard!!
        }
        _AddCard = ImageVector.Builder(
            name = "AddCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 459f)
                lineTo(820f, 459f)
                lineTo(820f, 320f)
                lineTo(140f, 320f)
                lineTo(140f, 459f)
                close()
                moveTo(780f, 880f)
                lineTo(780f, 760f)
                lineTo(660f, 760f)
                lineTo(660f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 580f)
                lineTo(840f, 580f)
                lineTo(840f, 700f)
                lineTo(960f, 700f)
                lineTo(960f, 760f)
                lineTo(840f, 760f)
                lineTo(840f, 880f)
                lineTo(780f, 880f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 520f)
                lineTo(780f, 520f)
                quadTo(705.3f, 520f, 652.65f, 572.65f)
                quadTo(600f, 625.3f, 600f, 700f)
                lineTo(600f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _AddCard!!
    }

@Suppress("ObjectPropertyName")
private var _AddCard: ImageVector? = null
