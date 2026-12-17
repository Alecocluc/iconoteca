package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Amend: ImageVector
    get() {
        if (_Amend != null) {
            return _Amend!!
        }
        _Amend = ImageVector.Builder(
            name = "Amend",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 620f)
                lineTo(680f, 620f)
                lineTo(680f, 560f)
                lineTo(280f, 560f)
                lineTo(280f, 620f)
                close()
                moveTo(280f, 480f)
                lineTo(440f, 480f)
                lineTo(440f, 420f)
                lineTo(383f, 420f)
                quadTo(403f, 401f, 428f, 390.5f)
                quadTo(453f, 380f, 480f, 380f)
                quadTo(527f, 380f, 563.5f, 407.5f)
                quadTo(600f, 435f, 614f, 480f)
                lineTo(676f, 480f)
                quadTo(662f, 410f, 607f, 365f)
                quadTo(552f, 320f, 480f, 320f)
                quadTo(441f, 320f, 404.5f, 335f)
                quadTo(368f, 350f, 340f, 378f)
                lineTo(340f, 320f)
                lineTo(280f, 320f)
                lineTo(280f, 480f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Amend!!
    }

@Suppress("ObjectPropertyName")
private var _Amend: ImageVector? = null
