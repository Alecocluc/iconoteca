package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AccountBalance: ImageVector
    get() {
        if (_AccountBalance != null) {
            return _AccountBalance!!
        }
        _AccountBalance = ImageVector.Builder(
            name = "AccountBalance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 719f)
                lineTo(212f, 380f)
                lineTo(272f, 380f)
                lineTo(272f, 719f)
                lineTo(212f, 719f)
                close()
                moveTo(454f, 719f)
                lineTo(454f, 380f)
                lineTo(514f, 380f)
                lineTo(514f, 719f)
                lineTo(454f, 719f)
                close()
                moveTo(80f, 839f)
                lineTo(80f, 779f)
                lineTo(880f, 779f)
                lineTo(880f, 839f)
                lineTo(80f, 839f)
                close()
                moveTo(688f, 719f)
                lineTo(688f, 380f)
                lineTo(748f, 380f)
                lineTo(748f, 719f)
                lineTo(688f, 719f)
                close()
                moveTo(80f, 320f)
                lineTo(80f, 267f)
                lineTo(480f, 39f)
                lineTo(880f, 267f)
                lineTo(880f, 320f)
                lineTo(80f, 320f)
                close()
                moveTo(214f, 260f)
                lineTo(746f, 260f)
                lineTo(214f, 260f)
                close()
                moveTo(214f, 260f)
                lineTo(746f, 260f)
                lineTo(480f, 108f)
                lineTo(214f, 260f)
                close()
            }
        }.build()
        return _AccountBalance!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalance: ImageVector? = null
