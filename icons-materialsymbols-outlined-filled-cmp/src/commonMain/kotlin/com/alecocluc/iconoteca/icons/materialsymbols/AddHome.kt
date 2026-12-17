package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddHome: ImageVector
    get() {
        if (_AddHome != null) {
            return _AddHome!!
        }
        _AddHome = ImageVector.Builder(
            name = "AddHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(718f, 780f)
                lineTo(751f, 780f)
                lineTo(751f, 670f)
                lineTo(861f, 670f)
                lineTo(861f, 637f)
                lineTo(751f, 637f)
                lineTo(751f, 527f)
                lineTo(718f, 527f)
                lineTo(718f, 637f)
                lineTo(608f, 637f)
                lineTo(608f, 670f)
                lineTo(718f, 670f)
                lineTo(718f, 780f)
                close()
                moveTo(600f, 785.3f)
                quadTo(545f, 730.61f, 545f, 653f)
                quadTo(545f, 574.57f, 599.99f, 519.28f)
                quadTo(654.97f, 464f, 732.99f, 464f)
                quadTo(811f, 464f, 866f, 519.28f)
                quadTo(921f, 574.57f, 921f, 653f)
                quadTo(921f, 730.61f, 866.01f, 785.3f)
                quadTo(811.03f, 840f, 733.01f, 840f)
                quadTo(655f, 840f, 600f, 785.3f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 280f)
                lineTo(480f, 40f)
                lineTo(800f, 280f)
                lineTo(800f, 414f)
                quadTo(786f, 409f, 770.67f, 406f)
                quadTo(755.33f, 403f, 740f, 403f)
                quadTo(634f, 403f, 559.5f, 475.5f)
                quadTo(485f, 548f, 485f, 653f)
                quadTo(485f, 681.17f, 491.5f, 707.59f)
                quadTo(498f, 734f, 510f, 760f)
                lineTo(160f, 760f)
                close()
            }
        }.build()
        return _AddHome!!
    }

@Suppress("ObjectPropertyName")
private var _AddHome: ImageVector? = null
