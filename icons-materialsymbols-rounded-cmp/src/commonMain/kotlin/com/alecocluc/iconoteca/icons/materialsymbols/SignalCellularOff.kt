package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SignalCellularOff: ImageVector
    get() {
        if (_SignalCellularOff != null) {
            return _SignalCellularOff!!
        }
        _SignalCellularOff = ImageVector.Builder(
            name = "SignalCellularOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 820f)
                lineTo(734f, 820f)
                lineTo(479f, 565f)
                lineTo(224f, 820f)
                close()
                moveTo(152f, 880f)
                quadTo(132f, 880f, 124.5f, 861.5f)
                quadTo(117f, 843f, 131f, 829f)
                lineTo(437f, 523f)
                lineTo(130f, 216f)
                quadTo(121f, 207f, 121f, 194.5f)
                quadTo(121f, 182f, 130f, 173f)
                quadTo(139f, 164f, 151.5f, 164f)
                quadTo(164f, 164f, 173f, 173f)
                lineTo(867f, 867f)
                quadTo(876f, 876f, 876f, 888f)
                quadTo(876f, 900f, 867f, 909f)
                quadTo(858f, 918f, 845.5f, 918f)
                quadTo(833f, 918f, 824f, 909f)
                lineTo(794f, 880f)
                lineTo(152f, 880f)
                close()
                moveTo(880f, 152f)
                lineTo(880f, 722f)
                quadTo(880f, 737f, 870.5f, 744.5f)
                quadTo(861f, 752f, 850f, 752f)
                quadTo(839f, 752f, 829.5f, 744.5f)
                quadTo(820f, 737f, 820f, 722f)
                lineTo(820f, 224f)
                lineTo(586f, 458f)
                quadTo(577f, 467f, 565f, 467f)
                quadTo(553f, 467f, 544f, 458f)
                quadTo(535f, 449f, 535f, 437f)
                quadTo(535f, 425f, 544f, 416f)
                lineTo(829f, 131f)
                quadTo(843f, 117f, 861.5f, 124.5f)
                quadTo(880f, 132f, 880f, 152f)
                close()
                moveTo(693f, 606f)
                close()
                moveTo(607f, 692f)
                close()
            }
        }.build()
        return _SignalCellularOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularOff: ImageVector? = null
