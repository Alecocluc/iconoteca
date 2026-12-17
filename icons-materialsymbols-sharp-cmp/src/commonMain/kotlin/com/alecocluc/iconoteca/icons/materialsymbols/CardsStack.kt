package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CardsStack: ImageVector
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
                moveTo(703f, 724f)
                lineTo(770f, 724f)
                lineTo(777f, 776f)
                lineTo(174f, 848f)
                lineTo(100f, 311f)
                lineTo(159f, 304f)
                lineTo(226f, 782f)
                lineTo(703f, 724f)
                close()
                moveTo(220f, 664f)
                lineTo(220f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 664f)
                lineTo(220f, 664f)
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
            }
        }.build()
        return _CardsStack!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStack: ImageVector? = null
