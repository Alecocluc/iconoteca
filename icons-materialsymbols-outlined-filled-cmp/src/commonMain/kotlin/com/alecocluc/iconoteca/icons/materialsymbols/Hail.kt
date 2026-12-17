package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hail: ImageVector
    get() {
        if (_Hail != null) {
            return _Hail!!
        }
        _Hail = ImageVector.Builder(
            name = "Hail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167f, 880f)
                lineTo(167f, 657f)
                lineTo(271f, 657f)
                lineTo(271f, 880f)
                lineTo(167f, 880f)
                close()
                moveTo(379f, 880f)
                lineTo(379f, 365f)
                quadTo(325f, 389f, 298f, 432f)
                quadTo(271f, 475f, 271f, 544f)
                lineTo(211f, 544f)
                quadTo(211f, 422f, 284f, 355f)
                quadTo(357f, 288f, 482f, 288f)
                quadTo(591f, 288f, 649f, 247.5f)
                quadTo(707f, 207f, 707f, 104f)
                lineTo(767f, 104f)
                quadTo(767f, 199f, 723.5f, 257.5f)
                quadTo(680f, 316f, 590f, 337f)
                lineTo(590f, 880f)
                lineTo(530f, 880f)
                lineTo(530f, 625f)
                lineTo(439f, 625f)
                lineTo(439f, 880f)
                lineTo(379f, 880f)
                close()
                moveTo(482.08f, 226f)
                quadTo(452f, 226f, 430.5f, 204.58f)
                quadTo(409f, 183.16f, 409f, 153.08f)
                quadTo(409f, 123f, 430.42f, 101.5f)
                quadTo(451.84f, 80f, 481.92f, 80f)
                quadTo(512f, 80f, 533.5f, 101.42f)
                quadTo(555f, 122.84f, 555f, 152.92f)
                quadTo(555f, 183f, 533.58f, 204.5f)
                quadTo(512.16f, 226f, 482.08f, 226f)
                close()
            }
        }.build()
        return _Hail!!
    }

@Suppress("ObjectPropertyName")
private var _Hail: ImageVector? = null
