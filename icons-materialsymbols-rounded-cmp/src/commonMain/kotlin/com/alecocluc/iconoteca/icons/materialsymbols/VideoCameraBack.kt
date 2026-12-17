package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoCameraBack: ImageVector
    get() {
        if (_VideoCameraBack != null) {
            return _VideoCameraBack!!
        }
        _VideoCameraBack = ImageVector.Builder(
            name = "VideoCameraBack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235f, 627f)
                lineTo(575f, 627f)
                quadTo(584.21f, 627f, 588.1f, 619f)
                quadTo(592f, 611f, 587f, 603f)
                lineTo(488f, 468f)
                quadTo(485.71f, 465f, 482.67f, 463.5f)
                quadTo(479.62f, 462f, 475.81f, 462f)
                quadTo(472f, 462f, 469.09f, 463.5f)
                quadTo(466.18f, 465f, 464f, 468f)
                lineTo(382f, 577f)
                quadTo(380f, 580f, 376.5f, 581f)
                quadTo(373f, 582f, 370f, 582f)
                quadTo(367f, 582f, 363.5f, 581f)
                quadTo(360f, 580f, 358f, 577f)
                lineTo(311f, 517f)
                quadTo(308.55f, 514.14f, 305.27f, 513.07f)
                quadTo(302f, 512f, 299f, 512f)
                quadTo(296f, 512f, 292.5f, 513.5f)
                quadTo(289f, 515f, 287f, 518f)
                lineTo(223f, 603f)
                quadTo(218f, 611f, 221.9f, 619f)
                quadTo(225.79f, 627f, 235f, 627f)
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
        return _VideoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraBack: ImageVector? = null
