package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CardsStack: ImageVector
    get() {
        if (_CardsStack != null) {
            return _CardsStack!!
        }
        _CardsStack = ImageVector.Builder(
            name = "CardsStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165f, 790f)
                lineTo(107f, 370f)
                quadTo(104f, 346f, 119f, 326.5f)
                quadTo(134f, 307f, 158f, 304f)
                lineTo(226f, 782f)
                lineTo(703f, 725f)
                lineTo(768f, 725f)
                quadTo(768f, 748f, 753.5f, 764f)
                quadTo(739f, 780f, 716f, 783f)
                lineTo(232f, 842f)
                quadTo(208f, 845f, 188.45f, 829.93f)
                quadTo(168.91f, 814.86f, 165f, 790f)
                close()
                moveTo(280f, 664f)
                quadTo(256f, 664f, 238f, 646f)
                quadTo(220f, 628f, 220f, 604f)
                lineTo(220f, 180f)
                quadTo(220f, 156f, 238f, 138f)
                quadTo(256f, 120f, 280f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 604f)
                quadTo(880f, 628f, 862f, 646f)
                quadTo(844f, 664f, 820f, 664f)
                lineTo(280f, 664f)
                close()
                moveTo(280f, 604f)
                lineTo(820f, 604f)
                lineTo(820f, 180f)
                lineTo(280f, 180f)
                lineTo(280f, 604f)
                close()
                moveTo(280f, 604f)
                lineTo(280f, 180f)
                lineTo(280f, 604f)
                close()
                moveTo(226f, 782f)
                close()
                moveTo(390f, 352f)
                lineTo(710f, 352f)
                lineTo(710f, 292f)
                lineTo(390f, 292f)
                lineTo(390f, 352f)
                close()
                moveTo(390f, 492f)
                lineTo(589f, 492f)
                lineTo(589f, 432f)
                lineTo(390f, 432f)
                lineTo(390f, 492f)
                close()
            }
        }.build()
        return _CardsStack!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStack: ImageVector? = null
