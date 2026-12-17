package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HangoutVideo: ImageVector
    get() {
        if (_HangoutVideo != null) {
            return _HangoutVideo!!
        }
        _HangoutVideo = ImageVector.Builder(
            name = "HangoutVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 636f)
                lineTo(528f, 636f)
                quadTo(540.75f, 636f, 549.38f, 627.37f)
                quadTo(558f, 618.75f, 558f, 606f)
                lineTo(558f, 513f)
                lineTo(679f, 608f)
                quadTo(690f, 617f, 702.5f, 610.5f)
                quadTo(715f, 604f, 715f, 590f)
                lineTo(715f, 370f)
                quadTo(715f, 356f, 702.5f, 349.5f)
                quadTo(690f, 343f, 679f, 352f)
                lineTo(558f, 447f)
                lineTo(558f, 354f)
                quadTo(558f, 341.25f, 549.38f, 332.62f)
                quadTo(540.75f, 324f, 528f, 324f)
                lineTo(276f, 324f)
                quadTo(263.25f, 324f, 254.63f, 332.62f)
                quadTo(246f, 341.25f, 246f, 354f)
                lineTo(246f, 606f)
                quadTo(246f, 618.75f, 254.63f, 627.37f)
                quadTo(263.25f, 636f, 276f, 636f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _HangoutVideo!!
    }

@Suppress("ObjectPropertyName")
private var _HangoutVideo: ImageVector? = null
