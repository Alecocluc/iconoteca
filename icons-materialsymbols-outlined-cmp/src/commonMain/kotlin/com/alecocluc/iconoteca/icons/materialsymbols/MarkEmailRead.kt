package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MarkEmailRead: ImageVector
    get() {
        if (_MarkEmailRead != null) {
            return _MarkEmailRead!!
        }
        _MarkEmailRead = ImageVector.Builder(
            name = "MarkEmailRead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(633f, 880f)
                lineTo(472f, 719f)
                lineTo(515f, 676f)
                lineTo(633f, 794f)
                lineTo(877f, 550f)
                lineTo(920f, 593f)
                lineTo(633f, 880f)
                close()
                moveTo(478f, 433f)
                lineTo(812f, 220f)
                lineTo(144f, 220f)
                lineTo(478f, 433f)
                close()
                moveTo(478f, 493f)
                lineTo(140f, 276f)
                lineTo(140f, 728f)
                lineTo(396f, 728f)
                lineTo(456f, 788f)
                lineTo(140f, 788f)
                quadTo(116f, 788f, 98f, 770f)
                quadTo(80f, 752f, 80f, 728f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(817f, 160f)
                quadTo(841f, 160f, 859f, 178f)
                quadTo(877f, 196f, 877f, 220f)
                lineTo(877f, 464f)
                lineTo(817f, 524f)
                lineTo(817f, 276f)
                lineTo(478f, 493f)
                close()
                moveTo(479f, 502f)
                close()
                moveTo(478f, 433f)
                close()
                moveTo(479f, 493f)
                close()
            }
        }.build()
        return _MarkEmailRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailRead: ImageVector? = null
