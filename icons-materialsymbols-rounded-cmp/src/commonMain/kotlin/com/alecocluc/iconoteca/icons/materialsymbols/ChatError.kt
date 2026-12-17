package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChatError: ImageVector
    get() {
        if (_ChatError != null) {
            return _ChatError!!
        }
        _ChatError = ImageVector.Builder(
            name = "ChatError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 442f)
                lineTo(563f, 525f)
                quadTo(572f, 534f, 584f, 534f)
                quadTo(596f, 534f, 605f, 525f)
                quadTo(614f, 516f, 614f, 504f)
                quadTo(614f, 492f, 605f, 483f)
                lineTo(522f, 400f)
                lineTo(605f, 317f)
                quadTo(614f, 308f, 614f, 296f)
                quadTo(614f, 284f, 605f, 275f)
                quadTo(596f, 266f, 584f, 266f)
                quadTo(572f, 266f, 563f, 275f)
                lineTo(480f, 358f)
                lineTo(397f, 275f)
                quadTo(388f, 266f, 376f, 266f)
                quadTo(364f, 266f, 355f, 275f)
                quadTo(346f, 284f, 346f, 296f)
                quadTo(346f, 308f, 355f, 317f)
                lineTo(438f, 400f)
                lineTo(355f, 483f)
                quadTo(346f, 492f, 346f, 504f)
                quadTo(346f, 516f, 355f, 525f)
                quadTo(364f, 534f, 376f, 534f)
                quadTo(388f, 534f, 397f, 525f)
                lineTo(480f, 442f)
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
        return _ChatError!!
    }

@Suppress("ObjectPropertyName")
private var _ChatError: ImageVector? = null
