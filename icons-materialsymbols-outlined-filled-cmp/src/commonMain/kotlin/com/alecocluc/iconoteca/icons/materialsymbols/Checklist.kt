package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Checklist: ImageVector
    get() {
        if (_Checklist != null) {
            return _Checklist!!
        }
        _Checklist = ImageVector.Builder(
            name = "Checklist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 746f)
                lineTo(80f, 604f)
                lineTo(122f, 562f)
                lineTo(222f, 661f)
                lineTo(401f, 482f)
                lineTo(443f, 525f)
                lineTo(222f, 746f)
                close()
                moveTo(222f, 426f)
                lineTo(80f, 284f)
                lineTo(122f, 242f)
                lineTo(222f, 341f)
                lineTo(401f, 162f)
                lineTo(443f, 205f)
                lineTo(222f, 426f)
                close()
                moveTo(520f, 670f)
                lineTo(520f, 610f)
                lineTo(880f, 610f)
                lineTo(880f, 670f)
                lineTo(520f, 670f)
                close()
                moveTo(520f, 350f)
                lineTo(520f, 290f)
                lineTo(880f, 290f)
                lineTo(880f, 350f)
                lineTo(520f, 350f)
                close()
            }
        }.build()
        return _Checklist!!
    }

@Suppress("ObjectPropertyName")
private var _Checklist: ImageVector? = null
