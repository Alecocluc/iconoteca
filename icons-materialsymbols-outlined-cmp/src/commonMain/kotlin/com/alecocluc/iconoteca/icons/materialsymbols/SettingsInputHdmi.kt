package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SettingsInputHdmi: ImageVector
    get() {
        if (_SettingsInputHdmi != null) {
            return _SettingsInputHdmi!!
        }
        _SettingsInputHdmi = ImageVector.Builder(
            name = "SettingsInputHdmi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 880f)
                lineTo(320f, 760f)
                lineTo(200f, 521f)
                lineTo(200f, 280f)
                lineTo(240f, 280f)
                lineTo(240f, 140f)
                quadTo(240f, 117f, 258.5f, 98.5f)
                quadTo(277f, 80f, 300f, 80f)
                lineTo(660f, 80f)
                quadTo(683f, 80f, 701.5f, 98.5f)
                quadTo(720f, 117f, 720f, 140f)
                lineTo(720f, 280f)
                lineTo(760f, 280f)
                lineTo(760f, 521f)
                lineTo(640f, 760f)
                lineTo(640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(300f, 280f)
                lineTo(398f, 280f)
                lineTo(398f, 198f)
                lineTo(432f, 198f)
                lineTo(432f, 280f)
                lineTo(528f, 280f)
                lineTo(528f, 198f)
                lineTo(562f, 198f)
                lineTo(562f, 280f)
                lineTo(660f, 280f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 280f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 745f)
                lineTo(700f, 504f)
                lineTo(700f, 340f)
                lineTo(260f, 340f)
                lineTo(260f, 504f)
                lineTo(380f, 745f)
                lineTo(380f, 820f)
                close()
                moveTo(480f, 504f)
                close()
            }
        }.build()
        return _SettingsInputHdmi!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsInputHdmi: ImageVector? = null
