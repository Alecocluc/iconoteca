package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PresentToAll: ImageVector
    get() {
        if (_PresentToAll != null) {
            return _PresentToAll!!
        }
        _PresentToAll = ImageVector.Builder(
            name = "PresentToAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 438f)
                lineTo(451f, 603f)
                quadTo(451f, 615.33f, 460f, 623.66f)
                quadTo(469f, 632f, 481.23f, 632f)
                quadTo(493.46f, 632f, 501.73f, 623f)
                quadTo(510f, 614f, 510f, 602f)
                lineTo(510f, 438f)
                lineTo(568f, 497f)
                quadTo(577f, 506.17f, 589f, 506.58f)
                quadTo(601f, 507f, 610f, 497.95f)
                quadTo(619f, 488.89f, 619f, 476.45f)
                quadTo(619f, 464f, 610f, 455f)
                lineTo(500f, 345f)
                quadTo(491f, 336f, 479f, 336f)
                quadTo(467f, 336f, 458f, 345f)
                lineTo(348f, 455f)
                quadTo(339f, 464f, 339.5f, 476f)
                quadTo(340f, 488f, 349f, 497.39f)
                quadTo(358f, 506f, 370.5f, 506f)
                quadTo(383f, 506f, 392f, 497f)
                lineTo(451f, 438f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
        return _PresentToAll!!
    }

@Suppress("ObjectPropertyName")
private var _PresentToAll: ImageVector? = null
