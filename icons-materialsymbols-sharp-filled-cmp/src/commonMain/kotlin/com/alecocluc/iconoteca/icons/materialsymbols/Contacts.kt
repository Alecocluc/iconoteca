package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Contacts: ImageVector
    get() {
        if (_Contacts != null) {
            return _Contacts!!
        }
        _Contacts = ImageVector.Builder(
            name = "Contacts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 920f)
                lineTo(144f, 860f)
                lineTo(816f, 860f)
                lineTo(816f, 920f)
                lineTo(144f, 920f)
                close()
                moveTo(144f, 100f)
                lineTo(144f, 40f)
                lineTo(816f, 40f)
                lineTo(816f, 100f)
                lineTo(144f, 100f)
                close()
                moveTo(480f, 516f)
                quadTo(530f, 516f, 564f, 482f)
                quadTo(598f, 448f, 598f, 398f)
                quadTo(598f, 348f, 564f, 314f)
                quadTo(530f, 280f, 480f, 280f)
                quadTo(430f, 280f, 396f, 314f)
                quadTo(362f, 348f, 362f, 398f)
                quadTo(362f, 448f, 396f, 482f)
                quadTo(430f, 516f, 480f, 516f)
                close()
                moveTo(72f, 800f)
                lineTo(72f, 160f)
                lineTo(888f, 160f)
                lineTo(888f, 800f)
                lineTo(72f, 800f)
                close()
                moveTo(220f, 740f)
                lineTo(740f, 740f)
                quadTo(691f, 677f, 619.5f, 645.5f)
                quadTo(548f, 614f, 480f, 614f)
                quadTo(411f, 614f, 341f, 645.5f)
                quadTo(271f, 677f, 220f, 740f)
                close()
            }
        }.build()
        return _Contacts!!
    }

@Suppress("ObjectPropertyName")
private var _Contacts: ImageVector? = null
