package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FileSaveOff: ImageVector
    get() {
        if (_FileSaveOff != null) {
            return _FileSaveOff!!
        }
        _FileSaveOff = ImageVector.Builder(
            name = "FileSaveOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 960f)
                lineTo(580f, 900f)
                lineTo(812f, 900f)
                lineTo(520f, 608f)
                lineTo(520f, 800f)
                lineTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 248f)
                lineTo(38f, 126f)
                lineTo(80f, 84f)
                lineTo(896f, 900f)
                lineTo(896f, 960f)
                lineTo(580f, 960f)
                close()
                moveTo(824f, 742f)
                lineTo(782f, 700f)
                lineTo(834f, 648f)
                lineTo(876f, 690f)
                lineTo(824f, 742f)
                close()
                moveTo(760f, 679f)
                lineTo(700f, 619f)
                lineTo(700f, 541f)
                lineTo(760f, 541f)
                lineTo(760f, 679f)
                close()
                moveTo(562f, 481f)
                lineTo(179f, 98f)
                quadTo(186f, 90f, 196f, 85f)
                quadTo(206f, 80f, 220f, 80f)
                lineTo(526f, 80f)
                lineTo(760f, 314f)
                lineTo(760f, 481f)
                lineTo(562f, 481f)
                close()
                moveTo(500f, 340f)
                lineTo(700f, 340f)
                lineTo(500f, 140f)
                lineTo(500f, 340f)
                close()
            }
        }.build()
        return _FileSaveOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileSaveOff: ImageVector? = null
