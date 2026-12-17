package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddCard: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 459f)
                lineTo(140f, 459f)
                lineTo(140f, 740f)
                lineTo(539f, 740f)
                lineTo(539f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 320f)
                lineTo(820f, 320f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 320f)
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
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _AddCard!!
    }

@Suppress("ObjectPropertyName")
private var _AddCard: ImageVector? = null
