package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Feedback: ImageVector
    get() {
        if (_Feedback != null) {
            return _Feedback!!
        }
        _Feedback = ImageVector.Builder(
            name = "Feedback",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.98f, 593f)
                quadTo(494f, 593f, 503.5f, 583.52f)
                quadTo(513f, 574.04f, 513f, 560.02f)
                quadTo(513f, 546f, 503.52f, 536.5f)
                quadTo(494.04f, 527f, 480.02f, 527f)
                quadTo(466f, 527f, 456.5f, 536.48f)
                quadTo(447f, 545.96f, 447f, 559.98f)
                quadTo(447f, 574f, 456.48f, 583.5f)
                quadTo(465.96f, 593f, 479.98f, 593f)
                close()
                moveTo(501.5f, 442.37f)
                quadTo(510f, 433.75f, 510f, 421f)
                lineTo(510f, 230f)
                quadTo(510f, 217.25f, 501.32f, 208.62f)
                quadTo(492.65f, 200f, 479.82f, 200f)
                quadTo(467f, 200f, 458.5f, 208.62f)
                quadTo(450f, 217.25f, 450f, 230f)
                lineTo(450f, 421f)
                quadTo(450f, 433.75f, 458.68f, 442.37f)
                quadTo(467.35f, 451f, 480.18f, 451f)
                quadTo(493f, 451f, 501.5f, 442.37f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Feedback!!
    }

@Suppress("ObjectPropertyName")
private var _Feedback: ImageVector? = null
