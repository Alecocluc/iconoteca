package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DriveFolderUpload: ImageVector
    get() {
        if (_DriveFolderUpload != null) {
            return _DriveFolderUpload!!
        }
        _DriveFolderUpload = ImageVector.Builder(
            name = "DriveFolderUpload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(450f, 680f)
                lineTo(510f, 680f)
                lineTo(510f, 453f)
                lineTo(584f, 527f)
                lineTo(626f, 485f)
                lineTo(480f, 339f)
                lineTo(334f, 485f)
                lineTo(376f, 527f)
                lineTo(450f, 453f)
                lineTo(450f, 680f)
                close()
            }
        }.build()
        return _DriveFolderUpload!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFolderUpload: ImageVector? = null
