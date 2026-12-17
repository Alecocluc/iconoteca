package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestTag: ImageVector
    get() {
        if (_NestTag != null) {
            return _NestTag!!
        }
        _NestTag = ImageVector.Builder(
            name = "NestTag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.87f, 880f)
                quadTo(367f, 880f, 288.5f, 801.33f)
                quadTo(210f, 722.67f, 210f, 609.73f)
                quadTo(210f, 519f, 265f, 446.28f)
                quadTo(320f, 373.55f, 410f, 348f)
                lineTo(410f, 110f)
                quadTo(410f, 98f, 418.63f, 89f)
                quadTo(427.25f, 80f, 440f, 80f)
                lineTo(520f, 80f)
                quadTo(532f, 80f, 541f, 89f)
                quadTo(550f, 98f, 550f, 110f)
                lineTo(550f, 348f)
                quadTo(639f, 373.55f, 694.5f, 446.28f)
                quadTo(750f, 519f, 750f, 609.73f)
                quadTo(750f, 722.67f, 670.89f, 801.33f)
                quadTo(591.78f, 880f, 479.87f, 880f)
                close()
                moveTo(479.89f, 820f)
                quadTo(567f, 820f, 628.5f, 759.13f)
                quadTo(690f, 698.26f, 690f, 610.11f)
                quadTo(690f, 523f, 628.62f, 461.5f)
                quadTo(567.23f, 400f, 480.14f, 400f)
                quadTo(392f, 400f, 331f, 461.38f)
                quadTo(270f, 522.77f, 270f, 609.86f)
                quadTo(270f, 698f, 330.87f, 759f)
                quadTo(391.74f, 820f, 479.89f, 820f)
                close()
            }
        }.build()
        return _NestTag!!
    }

@Suppress("ObjectPropertyName")
private var _NestTag: ImageVector? = null
