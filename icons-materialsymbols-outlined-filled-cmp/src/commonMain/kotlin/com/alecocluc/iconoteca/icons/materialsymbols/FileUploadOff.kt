package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FileUploadOff: ImageVector
    get() {
        if (_FileUploadOff != null) {
            return _FileUploadOff!!
        }
        _FileUploadOff = ImageVector.Builder(
            name = "FileUploadOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 160f)
                lineTo(673f, 353f)
                lineTo(630f, 396f)
                lineTo(510f, 276f)
                lineTo(510f, 424f)
                lineTo(450f, 364f)
                lineTo(450f, 276f)
                lineTo(406f, 320f)
                lineTo(363f, 277f)
                lineTo(480f, 160f)
                close()
                moveTo(450f, 647f)
                lineTo(450f, 450f)
                lineTo(510f, 510f)
                lineTo(510f, 647f)
                lineTo(450f, 647f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 597f)
                lineTo(220f, 597f)
                lineTo(220f, 740f)
                lineTo(654f, 740f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(800f, 718f)
                lineTo(740f, 658f)
                lineTo(740f, 597f)
                lineTo(800f, 597f)
                lineTo(800f, 718f)
                close()
            }
        }.build()
        return _FileUploadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileUploadOff: ImageVector? = null
