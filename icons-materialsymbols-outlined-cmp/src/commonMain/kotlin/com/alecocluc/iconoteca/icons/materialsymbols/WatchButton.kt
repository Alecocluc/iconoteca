package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WatchButton: ImageVector
    get() {
        if (_WatchButton != null) {
            return _WatchButton!!
        }
        _WatchButton = ImageVector.Builder(
            name = "WatchButton",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177f, 920f)
                lineTo(127f, 889f)
                quadTo(182f, 795f, 191f, 692f)
                quadTo(200f, 589f, 200f, 480f)
                quadTo(200f, 372f, 191f, 269f)
                quadTo(182f, 166f, 127f, 72f)
                lineTo(177f, 40f)
                quadTo(194f, 69f, 206.5f, 99f)
                quadTo(219f, 129f, 228f, 160f)
                lineTo(313f, 160f)
                quadTo(377f, 160f, 422f, 207f)
                quadTo(467f, 254f, 467f, 321f)
                lineTo(467f, 638f)
                quadTo(467f, 706f, 422f, 753f)
                quadTo(377f, 800f, 313f, 800f)
                lineTo(228f, 800f)
                quadTo(219f, 831f, 206.5f, 861f)
                quadTo(194f, 891f, 177f, 920f)
                close()
                moveTo(728f, 636f)
                lineTo(578f, 480f)
                lineTo(728f, 325f)
                lineTo(770f, 367f)
                lineTo(693f, 450f)
                lineTo(882f, 450f)
                lineTo(882f, 510f)
                lineTo(693f, 510f)
                lineTo(770f, 593f)
                lineTo(728f, 636f)
                close()
                moveTo(243f, 739f)
                lineTo(313f, 739f)
                quadTo(352f, 739f, 379.5f, 709.5f)
                quadTo(407f, 680f, 407f, 638f)
                lineTo(407f, 321f)
                quadTo(407f, 279f, 379.5f, 249.5f)
                quadTo(352f, 220f, 313f, 220f)
                lineTo(243f, 220f)
                quadTo(255f, 283f, 257.5f, 347.5f)
                quadTo(260f, 412f, 260f, 480f)
                quadTo(260f, 548f, 257f, 612.5f)
                quadTo(254f, 677f, 243f, 739f)
                close()
                moveTo(260f, 480f)
                close()
            }
        }.build()
        return _WatchButton!!
    }

@Suppress("ObjectPropertyName")
private var _WatchButton: ImageVector? = null
