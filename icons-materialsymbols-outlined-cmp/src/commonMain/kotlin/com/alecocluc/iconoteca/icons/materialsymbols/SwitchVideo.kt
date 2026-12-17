package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwitchVideo: ImageVector
    get() {
        if (_SwitchVideo != null) {
            return _SwitchVideo!!
        }
        _SwitchVideo = ImageVector.Builder(
            name = "SwitchVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 612f)
                lineTo(315f, 572f)
                lineTo(250f, 507f)
                lineTo(550f, 507f)
                lineTo(485f, 572f)
                lineTo(525f, 612f)
                lineTo(660f, 477f)
                lineTo(525f, 342f)
                lineTo(485f, 382f)
                lineTo(550f, 447f)
                lineTo(250f, 447f)
                lineTo(315f, 382f)
                lineTo(275f, 342f)
                lineTo(140f, 477f)
                lineTo(275f, 612f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(660f, 740f)
                lineTo(660f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _SwitchVideo!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchVideo: ImageVector? = null
