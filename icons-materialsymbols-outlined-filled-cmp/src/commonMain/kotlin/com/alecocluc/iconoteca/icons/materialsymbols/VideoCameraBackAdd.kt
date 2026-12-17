package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VideoCameraBackAdd: ImageVector
    get() {
        if (_VideoCameraBackAdd != null) {
            return _VideoCameraBackAdd!!
        }
        _VideoCameraBackAdd = ImageVector.Builder(
            name = "VideoCameraBackAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 411f)
                quadTo(104f, 433f, 135f, 444f)
                quadTo(166f, 455f, 198f, 455f)
                quadTo(272f, 455f, 323.5f, 403f)
                quadTo(375f, 351f, 375f, 277f)
                quadTo(375f, 245f, 364f, 214.5f)
                quadTo(353f, 184f, 331f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(168f, 395f)
                lineTo(168f, 308f)
                lineTo(80f, 308f)
                lineTo(80f, 248f)
                lineTo(168f, 248f)
                lineTo(168f, 160f)
                lineTo(228f, 160f)
                lineTo(228f, 248f)
                lineTo(315f, 248f)
                lineTo(315f, 308f)
                lineTo(228f, 308f)
                lineTo(228f, 395f)
                lineTo(168f, 395f)
                close()
                moveTo(205f, 627f)
                lineTo(605f, 627f)
                lineTo(476f, 452f)
                lineTo(370f, 592f)
                lineTo(299f, 502f)
                lineTo(205f, 627f)
                close()
            }
        }.build()
        return _VideoCameraBackAdd!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraBackAdd: ImageVector? = null
