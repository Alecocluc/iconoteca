package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideoCameraBack: ImageVector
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
                moveTo(205f, 627f)
                lineTo(605f, 627f)
                lineTo(476f, 452f)
                lineTo(370f, 592f)
                lineTo(299f, 502f)
                lineTo(205f, 627f)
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
                lineTo(880f, 275f)
                lineTo(880f, 685f)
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
