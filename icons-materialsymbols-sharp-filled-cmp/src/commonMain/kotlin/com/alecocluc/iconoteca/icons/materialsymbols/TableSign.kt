package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableSign: ImageVector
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
                moveTo(479.8f, 553f)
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
                lineTo(450f, 688f)
                quadTo(432f, 680f, 420.5f, 662.5f)
                quadTo(409f, 645f, 409f, 624.46f)
                quadTo(409f, 594.98f, 429.35f, 573.99f)
                quadTo(449.71f, 553f, 479.8f, 553f)
                close()
                moveTo(285f, 244f)
                lineTo(285f, 304f)
                lineTo(675f, 304f)
                lineTo(675f, 244f)
                lineTo(285f, 244f)
                close()
                moveTo(120f, 633f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 633f)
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
                quadTo(419f, 485f, 401.61f, 495.67f)
                quadTo(384.23f, 506.33f, 370f, 521f)
                quadTo(350f, 543f, 339.5f, 572f)
                quadTo(329f, 601f, 331f, 633f)
                lineTo(120f, 633f)
                close()
            }
        }.build()
        return _TableSign!!
    }

@Suppress("ObjectPropertyName")
private var _TableSign: ImageVector? = null
