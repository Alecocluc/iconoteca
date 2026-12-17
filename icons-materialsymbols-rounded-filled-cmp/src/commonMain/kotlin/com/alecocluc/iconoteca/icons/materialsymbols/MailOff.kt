package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MailOff: ImageVector
    get() {
        if (_MailOff != null) {
            return _MailOff!!
        }
        _MailOff = ImageVector.Builder(
            name = "MailOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(765f, 850f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(134f, 220f)
                lineTo(76f, 162f)
                quadTo(67f, 153f, 67f, 140.5f)
                quadTo(67f, 128f, 76f, 119f)
                quadTo(85f, 110f, 97.5f, 110f)
                quadTo(110f, 110f, 119f, 119f)
                lineTo(808f, 808f)
                quadTo(817f, 817f, 817f, 829f)
                quadTo(817f, 841f, 808f, 850f)
                quadTo(799f, 859f, 786.5f, 859f)
                quadTo(774f, 859f, 765f, 850f)
                close()
                moveTo(844.5f, 751f)
                quadTo(836f, 750f, 829f, 743f)
                lineTo(543f, 457f)
                lineTo(808f, 283f)
                quadTo(818f, 276f, 819f, 266.5f)
                quadTo(820f, 257f, 815f, 249f)
                quadTo(810f, 241f, 801f, 238f)
                quadTo(792f, 235f, 781f, 242f)
                lineTo(507f, 421f)
                lineTo(297f, 211f)
                quadTo(290f, 204f, 289f, 195.5f)
                quadTo(288f, 187f, 291f, 179f)
                quadTo(294f, 171f, 301f, 165.5f)
                quadTo(308f, 160f, 318f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 722f)
                quadTo(880f, 732f, 874.5f, 739f)
                quadTo(869f, 746f, 861f, 749f)
                quadTo(853f, 752f, 844.5f, 751f)
                close()
            }
        }.build()
        return _MailOff!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff: ImageVector? = null
