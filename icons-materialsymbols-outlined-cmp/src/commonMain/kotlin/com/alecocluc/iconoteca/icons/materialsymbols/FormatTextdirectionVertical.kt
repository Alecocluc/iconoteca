package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatTextdirectionVertical: ImageVector
    get() {
        if (_FormatTextdirectionVertical != null) {
            return _FormatTextdirectionVertical!!
        }
        _FormatTextdirectionVertical = ImageVector.Builder(
            name = "FormatTextdirectionVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 721f)
                lineTo(245f, 512f)
                quadTo(177f, 512f, 128.5f, 467f)
                quadTo(80f, 422f, 80f, 356f)
                quadTo(80f, 290f, 129f, 245.5f)
                quadTo(178f, 201f, 245f, 201f)
                lineTo(545f, 201f)
                lineTo(545f, 261f)
                lineTo(465f, 261f)
                lineTo(465f, 721f)
                lineTo(405f, 721f)
                lineTo(405f, 261f)
                lineTo(305f, 261f)
                lineTo(305f, 721f)
                lineTo(245f, 721f)
                close()
                moveTo(730f, 800f)
                lineTo(581f, 649f)
                lineTo(623f, 607f)
                lineTo(700f, 685f)
                lineTo(700f, 201f)
                lineTo(760f, 201f)
                lineTo(760f, 685f)
                lineTo(837f, 607f)
                lineTo(880f, 649f)
                lineTo(730f, 800f)
                close()
                moveTo(245f, 452f)
                lineTo(245f, 261f)
                quadTo(203f, 261f, 171.5f, 288f)
                quadTo(140f, 315f, 140f, 356.5f)
                quadTo(140f, 398f, 171.5f, 425f)
                quadTo(203f, 452f, 245f, 452f)
                close()
                moveTo(245f, 356f)
                close()
            }
        }.build()
        return _FormatTextdirectionVertical!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextdirectionVertical: ImageVector? = null
