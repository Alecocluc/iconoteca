package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InsertText: ImageVector
    get() {
        if (_InsertText != null) {
            return _InsertText!!
        }
        _InsertText = ImageVector.Builder(
            name = "InsertText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 640f)
                lineTo(450f, 380f)
                lineTo(330f, 380f)
                lineTo(330f, 320f)
                lineTo(630f, 320f)
                lineTo(630f, 380f)
                lineTo(510f, 380f)
                lineTo(510f, 640f)
                lineTo(450f, 640f)
                close()
                moveTo(40f, 920f)
                lineTo(40f, 707f)
                lineTo(119f, 707f)
                lineTo(119f, 253f)
                lineTo(40f, 253f)
                lineTo(40f, 40f)
                lineTo(253f, 40f)
                lineTo(253f, 119f)
                lineTo(707f, 119f)
                lineTo(707f, 40f)
                lineTo(920f, 40f)
                lineTo(920f, 253f)
                lineTo(841f, 253f)
                lineTo(841f, 707f)
                lineTo(920f, 707f)
                lineTo(920f, 920f)
                lineTo(707f, 920f)
                lineTo(707f, 841f)
                lineTo(253f, 841f)
                lineTo(253f, 920f)
                lineTo(40f, 920f)
                close()
                moveTo(253f, 781f)
                lineTo(707f, 781f)
                lineTo(707f, 707f)
                lineTo(781f, 707f)
                lineTo(781f, 253f)
                lineTo(707f, 253f)
                lineTo(707f, 179f)
                lineTo(253f, 179f)
                lineTo(253f, 253f)
                lineTo(179f, 253f)
                lineTo(179f, 707f)
                lineTo(253f, 707f)
                lineTo(253f, 781f)
                close()
                moveTo(100f, 193f)
                lineTo(193f, 193f)
                lineTo(193f, 100f)
                lineTo(100f, 100f)
                lineTo(100f, 193f)
                close()
                moveTo(767f, 193f)
                lineTo(860f, 193f)
                lineTo(860f, 100f)
                lineTo(767f, 100f)
                lineTo(767f, 193f)
                close()
                moveTo(767f, 860f)
                lineTo(860f, 860f)
                lineTo(860f, 767f)
                lineTo(767f, 767f)
                lineTo(767f, 860f)
                close()
                moveTo(100f, 860f)
                lineTo(193f, 860f)
                lineTo(193f, 767f)
                lineTo(100f, 767f)
                lineTo(100f, 860f)
                close()
                moveTo(193f, 193f)
                close()
                moveTo(767f, 193f)
                close()
                moveTo(767f, 767f)
                close()
                moveTo(193f, 767f)
                close()
            }
        }.build()
        return _InsertText!!
    }

@Suppress("ObjectPropertyName")
private var _InsertText: ImageVector? = null
