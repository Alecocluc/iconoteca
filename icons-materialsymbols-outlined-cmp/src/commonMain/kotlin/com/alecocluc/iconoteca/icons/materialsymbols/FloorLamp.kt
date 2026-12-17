package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FloorLamp: ImageVector
    get() {
        if (_FloorLamp != null) {
            return _FloorLamp!!
        }
        _FloorLamp = ImageVector.Builder(
            name = "FloorLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 760f)
                lineTo(450f, 440f)
                lineTo(227f, 440f)
                quadTo(211.55f, 440f, 202.27f, 427.5f)
                quadTo(193f, 415f, 198f, 401f)
                lineTo(284f, 122f)
                quadTo(290.11f, 103.25f, 306.13f, 91.62f)
                quadTo(322.16f, 80f, 342f, 80f)
                lineTo(618f, 80f)
                quadTo(637.84f, 80f, 653.87f, 91.62f)
                quadTo(669.89f, 103.25f, 676f, 122f)
                lineTo(762f, 401f)
                quadTo(767f, 415f, 757.73f, 427.5f)
                quadTo(748.45f, 440f, 733f, 440f)
                lineTo(510f, 440f)
                lineTo(510f, 760f)
                lineTo(450f, 760f)
                close()
                moveTo(267f, 380f)
                lineTo(693f, 380f)
                lineTo(619f, 140f)
                lineTo(341f, 140f)
                lineTo(267f, 380f)
                close()
                moveTo(330f, 880f)
                lineTo(330f, 820f)
                lineTo(630f, 820f)
                lineTo(630f, 880f)
                lineTo(330f, 880f)
                close()
                moveTo(480f, 260f)
                close()
            }
        }.build()
        return _FloorLamp!!
    }

@Suppress("ObjectPropertyName")
private var _FloorLamp: ImageVector? = null
