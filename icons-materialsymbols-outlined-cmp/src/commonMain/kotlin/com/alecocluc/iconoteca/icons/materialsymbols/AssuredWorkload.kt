package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AssuredWorkload: ImageVector
    get() {
        if (_AssuredWorkload != null) {
            return _AssuredWorkload!!
        }
        _AssuredWorkload = ImageVector.Builder(
            name = "AssuredWorkload",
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
                moveTo(80f, 320f)
                lineTo(80f, 267f)
                lineTo(480f, 39f)
                lineTo(880f, 267f)
                lineTo(880f, 320f)
                lineTo(80f, 320f)
                close()
                moveTo(214f, 260f)
                lineTo(746f, 260f)
                lineTo(480f, 108f)
                lineTo(214f, 260f)
                close()
                moveTo(80f, 839f)
                lineTo(80f, 779f)
                lineTo(580f, 779f)
                quadTo(582f, 793f, 583.5f, 807.5f)
                quadTo(585f, 822f, 591f, 839f)
                lineTo(80f, 839f)
                close()
                moveTo(688f, 548f)
                lineTo(688f, 380f)
                lineTo(748f, 380f)
                lineTo(748f, 518f)
                lineTo(688f, 548f)
                close()
                moveTo(800f, 960f)
                quadTo(731f, 943f, 685.5f, 880.5f)
                quadTo(640f, 818f, 640f, 742f)
                lineTo(640f, 640f)
                lineTo(800f, 560f)
                lineTo(960f, 640f)
                lineTo(960f, 742f)
                quadTo(960f, 818f, 914.5f, 880.5f)
                quadTo(869f, 943f, 800f, 960f)
                close()
                moveTo(779f, 840f)
                lineTo(921f, 698f)
                lineTo(893f, 670f)
                lineTo(779f, 784f)
                lineTo(720f, 725f)
                lineTo(692f, 753f)
                lineTo(779f, 840f)
                close()
                moveTo(214f, 260f)
                lineTo(746f, 260f)
                lineTo(214f, 260f)
                close()
            }
        }.build()
        return _AssuredWorkload!!
    }

@Suppress("ObjectPropertyName")
private var _AssuredWorkload: ImageVector? = null
