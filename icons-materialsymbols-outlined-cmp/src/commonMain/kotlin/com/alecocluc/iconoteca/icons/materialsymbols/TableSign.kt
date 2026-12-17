package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TableSign: ImageVector
    get() {
        if (_TableSign != null) {
            return _TableSign!!
        }
        _TableSign = ImageVector.Builder(
            name = "TableSign",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 479f)
                lineTo(675f, 479f)
                lineTo(675f, 419f)
                lineTo(285f, 419f)
                lineTo(285f, 479f)
                close()
                moveTo(285f, 304f)
                lineTo(675f, 304f)
                lineTo(675f, 244f)
                lineTo(285f, 244f)
                lineTo(285f, 304f)
                close()
                moveTo(480f, 356f)
                close()
                moveTo(450f, 820f)
                lineTo(450f, 688f)
                quadTo(432f, 680f, 420.5f, 662.5f)
                quadTo(409f, 645f, 409f, 624.46f)
                quadTo(409f, 594.98f, 429.35f, 573.99f)
                quadTo(449.71f, 553f, 479.8f, 553f)
                quadTo(509f, 553f, 530f, 573.99f)
                quadTo(551f, 594.98f, 551f, 624.46f)
                quadTo(551f, 645f, 539.5f, 662.5f)
                quadTo(528f, 680f, 510f, 688f)
                lineTo(510f, 820f)
                lineTo(686f, 820f)
                quadTo(710.75f, 820f, 728.38f, 837.62f)
                quadTo(746f, 855.25f, 746f, 880f)
                lineTo(213f, 880f)
                quadTo(213f, 855f, 230.25f, 837.5f)
                quadTo(247.5f, 820f, 273f, 820f)
                lineTo(450f, 820f)
                close()
                moveTo(180f, 633f)
                quadTo(156f, 633f, 138f, 615f)
                quadTo(120f, 597f, 120f, 573f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804f, 80f, 822f, 98f)
                quadTo(840f, 116f, 840f, 140f)
                lineTo(840f, 573f)
                quadTo(840f, 597f, 822f, 615f)
                quadTo(804f, 633f, 780f, 633f)
                lineTo(611f, 633f)
                quadTo(612f, 618f, 609.5f, 602.5f)
                quadTo(607f, 587f, 601f, 573f)
                lineTo(780f, 573f)
                lineTo(780f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 573f)
                lineTo(359f, 573f)
                quadTo(353f, 587f, 350.5f, 602.5f)
                quadTo(348f, 618f, 349f, 633f)
                lineTo(180f, 633f)
                close()
            }
        }.build()
        return _TableSign!!
    }

@Suppress("ObjectPropertyName")
private var _TableSign: ImageVector? = null
