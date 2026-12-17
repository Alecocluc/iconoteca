package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TableSign: ImageVector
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
                moveTo(480f, 553f)
                quadTo(509f, 553f, 530f, 574f)
                quadTo(551f, 595f, 551f, 624f)
                quadTo(551f, 645f, 539.5f, 662.5f)
                quadTo(528f, 680f, 510f, 688f)
                lineTo(510f, 820f)
                lineTo(686f, 820f)
                quadTo(711f, 820f, 728.5f, 837.5f)
                quadTo(746f, 855f, 746f, 880f)
                lineTo(213f, 880f)
                quadTo(213f, 855f, 230.5f, 837.5f)
                quadTo(248f, 820f, 273f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 688f)
                quadTo(432f, 680f, 420.5f, 662.5f)
                quadTo(409f, 645f, 409f, 624f)
                quadTo(409f, 595f, 429.5f, 574f)
                quadTo(450f, 553f, 480f, 553f)
                close()
                moveTo(285f, 244f)
                lineTo(285f, 304f)
                lineTo(675f, 304f)
                lineTo(675f, 244f)
                lineTo(285f, 244f)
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
                lineTo(629f, 633f)
                quadTo(631f, 601f, 620f, 572f)
                quadTo(609f, 543f, 589f, 521f)
                quadTo(575f, 506f, 558f, 495.5f)
                quadTo(541f, 485f, 521f, 479f)
                lineTo(675f, 479f)
                lineTo(675f, 419f)
                lineTo(285f, 419f)
                lineTo(285f, 479f)
                lineTo(439f, 479f)
                quadTo(419f, 485f, 401.5f, 495.5f)
                quadTo(384f, 506f, 370f, 521f)
                quadTo(350f, 543f, 339.5f, 572f)
                quadTo(329f, 601f, 331f, 633f)
                lineTo(180f, 633f)
                close()
            }
        }.build()
        return _TableSign!!
    }

@Suppress("ObjectPropertyName")
private var _TableSign: ImageVector? = null
