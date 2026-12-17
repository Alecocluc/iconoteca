package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChecklistRtl: ImageVector
    get() {
        if (_ChecklistRtl != null) {
            return _ChecklistRtl!!
        }
        _ChecklistRtl = ImageVector.Builder(
            name = "ChecklistRtl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(659f, 746f)
                lineTo(517f, 604f)
                lineTo(559f, 562f)
                lineTo(659f, 661f)
                lineTo(838f, 482f)
                lineTo(880f, 525f)
                lineTo(659f, 746f)
                close()
                moveTo(659f, 426f)
                lineTo(517f, 284f)
                lineTo(559f, 242f)
                lineTo(659f, 341f)
                lineTo(838f, 162f)
                lineTo(880f, 205f)
                lineTo(659f, 426f)
                close()
                moveTo(80f, 670f)
                lineTo(80f, 610f)
                lineTo(440f, 610f)
                lineTo(440f, 670f)
                lineTo(80f, 670f)
                close()
                moveTo(80f, 350f)
                lineTo(80f, 290f)
                lineTo(440f, 290f)
                lineTo(440f, 350f)
                lineTo(80f, 350f)
                close()
            }
        }.build()
        return _ChecklistRtl!!
    }

@Suppress("ObjectPropertyName")
private var _ChecklistRtl: ImageVector? = null
