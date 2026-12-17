package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Password: ImageVector
    get() {
        if (_Password != null) {
            return _Password!!
        }
        _Password = ImageVector.Builder(
            name = "Password",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 699f)
                lineTo(880f, 699f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(118f, 506f)
                lineTo(78f, 484f)
                lineTo(118f, 416f)
                lineTo(40f, 416f)
                lineTo(40f, 371f)
                lineTo(118f, 371f)
                lineTo(78f, 303f)
                lineTo(118f, 281f)
                lineTo(156f, 348f)
                lineTo(194f, 281f)
                lineTo(234f, 303f)
                lineTo(194f, 371f)
                lineTo(272f, 371f)
                lineTo(272f, 416f)
                lineTo(194f, 416f)
                lineTo(234f, 484f)
                lineTo(194f, 506f)
                lineTo(156f, 439f)
                lineTo(118f, 506f)
                close()
                moveTo(442f, 506f)
                lineTo(402f, 482f)
                lineTo(442f, 414f)
                lineTo(364f, 414f)
                lineTo(364f, 369f)
                lineTo(442f, 369f)
                lineTo(402f, 301f)
                lineTo(442f, 279f)
                lineTo(480f, 346f)
                lineTo(518f, 279f)
                lineTo(558f, 301f)
                lineTo(518f, 369f)
                lineTo(596f, 369f)
                lineTo(596f, 414f)
                lineTo(518f, 414f)
                lineTo(558f, 482f)
                lineTo(518f, 506f)
                lineTo(480f, 439f)
                lineTo(442f, 506f)
                close()
                moveTo(766f, 506f)
                lineTo(726f, 482f)
                lineTo(766f, 414f)
                lineTo(688f, 414f)
                lineTo(688f, 369f)
                lineTo(766f, 369f)
                lineTo(726f, 301f)
                lineTo(766f, 279f)
                lineTo(804f, 346f)
                lineTo(842f, 279f)
                lineTo(882f, 301f)
                lineTo(842f, 369f)
                lineTo(920f, 369f)
                lineTo(920f, 414f)
                lineTo(842f, 414f)
                lineTo(882f, 482f)
                lineTo(842f, 506f)
                lineTo(804f, 439f)
                lineTo(766f, 506f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
