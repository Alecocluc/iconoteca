package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Mist: ImageVector
    get() {
        if (_Mist != null) {
            return _Mist!!
        }
        _Mist = ImageVector.Builder(
            name = "Mist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 750f)
                lineTo(130f, 690f)
                lineTo(590f, 690f)
                lineTo(590f, 750f)
                lineTo(130f, 750f)
                close()
                moveTo(690f, 750f)
                lineTo(690f, 690f)
                lineTo(830f, 690f)
                lineTo(830f, 750f)
                lineTo(690f, 750f)
                close()
                moveTo(130f, 590f)
                lineTo(130f, 530f)
                lineTo(270f, 530f)
                lineTo(270f, 590f)
                lineTo(130f, 590f)
                close()
                moveTo(370f, 590f)
                lineTo(370f, 530f)
                lineTo(830f, 530f)
                lineTo(830f, 590f)
                lineTo(370f, 590f)
                close()
                moveTo(130f, 430f)
                lineTo(130f, 370f)
                lineTo(630f, 370f)
                lineTo(630f, 430f)
                lineTo(130f, 430f)
                close()
                moveTo(730f, 430f)
                lineTo(730f, 370f)
                lineTo(830f, 370f)
                lineTo(830f, 430f)
                lineTo(730f, 430f)
                close()
                moveTo(130f, 270f)
                lineTo(130f, 210f)
                lineTo(390f, 210f)
                lineTo(390f, 270f)
                lineTo(130f, 270f)
                close()
                moveTo(490f, 270f)
                lineTo(490f, 210f)
                lineTo(830f, 210f)
                lineTo(830f, 270f)
                lineTo(490f, 270f)
                close()
            }
        }.build()
        return _Mist!!
    }

@Suppress("ObjectPropertyName")
private var _Mist: ImageVector? = null
