package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Sip: ImageVector
    get() {
        if (_Sip != null) {
            return _Sip!!
        }
        _Sip = ImageVector.Builder(
            name = "Sip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 603f)
                lineTo(513f, 603f)
                lineTo(513f, 357f)
                lineTo(453f, 357f)
                lineTo(453f, 603f)
                close()
                moveTo(573f, 603f)
                lineTo(623f, 603f)
                lineTo(623f, 514f)
                lineTo(773f, 514f)
                lineTo(773f, 357f)
                lineTo(573f, 357f)
                lineTo(573f, 603f)
                close()
                moveTo(186f, 603f)
                lineTo(386f, 603f)
                lineTo(386f, 455f)
                lineTo(236f, 455f)
                lineTo(236f, 407f)
                lineTo(386f, 407f)
                lineTo(386f, 357f)
                lineTo(186f, 357f)
                lineTo(186f, 505f)
                lineTo(336f, 505f)
                lineTo(336f, 553f)
                lineTo(186f, 553f)
                lineTo(186f, 603f)
                close()
                moveTo(623f, 464f)
                lineTo(623f, 407f)
                lineTo(723f, 407f)
                lineTo(723f, 464f)
                lineTo(623f, 464f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Sip!!
    }

@Suppress("ObjectPropertyName")
private var _Sip: ImageVector? = null
