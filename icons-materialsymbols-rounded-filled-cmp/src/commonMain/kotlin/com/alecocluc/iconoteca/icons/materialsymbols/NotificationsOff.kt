package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NotificationsOff: ImageVector
    get() {
        if (_NotificationsOff != null) {
            return _NotificationsOff!!
        }
        _NotificationsOff = ImageVector.Builder(
            name = "NotificationsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(679f, 760f)
                lineTo(190f, 760f)
                quadTo(177f, 760f, 168.5f, 751.5f)
                quadTo(160f, 743f, 160f, 730f)
                quadTo(160f, 717f, 168.5f, 708.5f)
                quadTo(177f, 700f, 190f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 363f, 248f, 331f)
                quadTo(256f, 299f, 273f, 270f)
                lineTo(316f, 396f)
                lineTo(96f, 176f)
                quadTo(87f, 167f, 87f, 155f)
                quadTo(87f, 143f, 96f, 134f)
                quadTo(105f, 125f, 117f, 125f)
                quadTo(129f, 125f, 138f, 134f)
                lineTo(822f, 819f)
                quadTo(831f, 828f, 831f, 840f)
                quadTo(831f, 852f, 822f, 861f)
                quadTo(813f, 870f, 801f, 870f)
                quadTo(789f, 870f, 780f, 861f)
                lineTo(679f, 760f)
                close()
                moveTo(720f, 559f)
                quadTo(720f, 568f, 714.5f, 575f)
                quadTo(709f, 582f, 701f, 586f)
                quadTo(693f, 590f, 684.5f, 588.5f)
                quadTo(676f, 587f, 669f, 580f)
                lineTo(338f, 250f)
                quadTo(333f, 245f, 330f, 238.5f)
                quadTo(327f, 232f, 327f, 224f)
                quadTo(327f, 216f, 330.5f, 208.5f)
                quadTo(334f, 201f, 341f, 196f)
                quadTo(359f, 183f, 379f, 175f)
                quadTo(399f, 167f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(621f, 179f, 670.5f, 245.5f)
                quadTo(720f, 312f, 720f, 396f)
                lineTo(720f, 559f)
                close()
                moveTo(480f, 880f)
                quadTo(449f, 880f, 425.5f, 862f)
                quadTo(402f, 844f, 402f, 815f)
                quadTo(402f, 808f, 406.5f, 804f)
                quadTo(411f, 800f, 418f, 800f)
                lineTo(542f, 800f)
                quadTo(549f, 800f, 553.5f, 804f)
                quadTo(558f, 808f, 558f, 815f)
                quadTo(558f, 844f, 534.5f, 862f)
                quadTo(511f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _NotificationsOff!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationsOff: ImageVector? = null
