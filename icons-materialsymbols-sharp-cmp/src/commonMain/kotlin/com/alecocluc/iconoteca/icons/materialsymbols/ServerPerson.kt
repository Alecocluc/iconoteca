package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ServerPerson: ImageVector
    get() {
        if (_ServerPerson != null) {
            return _ServerPerson!!
        }
        _ServerPerson = ImageVector.Builder(
            name = "ServerPerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(611f, 880f)
                lineTo(570f, 798f)
                lineTo(390f, 798f)
                lineTo(348f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(311f, 820f)
                lineTo(353f, 738f)
                lineTo(607f, 738f)
                lineTo(648f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(320f, 599f)
                lineTo(640f, 599f)
                lineTo(640f, 580f)
                quadTo(640f, 529f, 589.5f, 510.5f)
                quadTo(539f, 492f, 480f, 492f)
                quadTo(421f, 492f, 370.5f, 510.5f)
                quadTo(320f, 529f, 320f, 580f)
                lineTo(320f, 599f)
                close()
                moveTo(531.5f, 403.5f)
                quadTo(553f, 382f, 553f, 352f)
                quadTo(553f, 322f, 531.5f, 300.5f)
                quadTo(510f, 279f, 480f, 279f)
                quadTo(450f, 279f, 428.5f, 300.5f)
                quadTo(407f, 322f, 407f, 352f)
                quadTo(407f, 382f, 428.5f, 403.5f)
                quadTo(450f, 425f, 480f, 425f)
                quadTo(510f, 425f, 531.5f, 403.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ServerPerson!!
    }

@Suppress("ObjectPropertyName")
private var _ServerPerson: ImageVector? = null
