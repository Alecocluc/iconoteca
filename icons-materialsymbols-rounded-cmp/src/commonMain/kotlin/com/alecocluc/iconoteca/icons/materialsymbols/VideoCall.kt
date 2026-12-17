package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoCall: ImageVector
    get() {
        if (_VideoCall != null) {
            return _VideoCall!!
        }
        _VideoCall = ImageVector.Builder(
            name = "VideoCall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372f, 508f)
                lineTo(372f, 610f)
                quadTo(372f, 622.75f, 380.68f, 631.37f)
                quadTo(389.35f, 640f, 402.18f, 640f)
                quadTo(415f, 640f, 423.5f, 631.37f)
                quadTo(432f, 622.75f, 432f, 610f)
                lineTo(432f, 508f)
                lineTo(534f, 508f)
                quadTo(546.75f, 508f, 555.38f, 499.32f)
                quadTo(564f, 490.65f, 564f, 477.82f)
                quadTo(564f, 465f, 555.38f, 456.5f)
                quadTo(546.75f, 448f, 534f, 448f)
                lineTo(432f, 448f)
                lineTo(432f, 346f)
                quadTo(432f, 333.25f, 423.32f, 324.62f)
                quadTo(414.65f, 316f, 401.82f, 316f)
                quadTo(389f, 316f, 380.5f, 324.62f)
                quadTo(372f, 333.25f, 372f, 346f)
                lineTo(372f, 448f)
                lineTo(270f, 448f)
                quadTo(257.25f, 448f, 248.63f, 456.68f)
                quadTo(240f, 465.35f, 240f, 478.18f)
                quadTo(240f, 491f, 248.63f, 499.5f)
                quadTo(257.25f, 508f, 270f, 508f)
                lineTo(372f, 508f)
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
                lineTo(854f, 301f)
                quadTo(861f, 294f, 870.5f, 297.54f)
                quadTo(880f, 301.08f, 880f, 311f)
                lineTo(880f, 649f)
                quadTo(880f, 658.92f, 870.5f, 662.46f)
                quadTo(861f, 666f, 854f, 659f)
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
        return _VideoCall!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCall: ImageVector? = null
