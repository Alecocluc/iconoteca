package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Recommend: ImageVector
    get() {
        if (_Recommend != null) {
            return _Recommend!!
        }
        _Recommend = ImageVector.Builder(
            name = "Recommend",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 694f)
                lineTo(590f, 694f)
                quadTo(604f, 694f, 613.5f, 688f)
                quadTo(623f, 682f, 630f, 670f)
                lineTo(708f, 488f)
                quadTo(710f, 483f, 711.5f, 473f)
                quadTo(713f, 463f, 713f, 458f)
                lineTo(713f, 434f)
                quadTo(713f, 420f, 706.5f, 413.5f)
                quadTo(700f, 407f, 686f, 407f)
                lineTo(472f, 407f)
                lineTo(501f, 269f)
                quadTo(503f, 261f, 501f, 254f)
                quadTo(499f, 247f, 494f, 242f)
                lineTo(473f, 220f)
                lineTo(312f, 394f)
                lineTo(304f, 410f)
                quadTo(300f, 418f, 300f, 427f)
                lineTo(300f, 634f)
                quadTo(300f, 657f, 318f, 675.5f)
                quadTo(336f, 694f, 360f, 694f)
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
        return _Recommend!!
    }

@Suppress("ObjectPropertyName")
private var _Recommend: ImageVector? = null
