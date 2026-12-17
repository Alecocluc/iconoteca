package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VoiceChat: ImageVector
    get() {
        if (_VoiceChat != null) {
            return _VoiceChat!!
        }
        _VoiceChat = ImageVector.Builder(
            name = "VoiceChat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 430f)
                lineTo(290f, 430f)
                lineTo(290f, 370f)
                lineTo(250f, 370f)
                lineTo(250f, 430f)
                close()
                moveTo(350f, 510f)
                lineTo(390f, 510f)
                lineTo(390f, 290f)
                lineTo(350f, 290f)
                lineTo(350f, 510f)
                close()
                moveTo(460f, 590f)
                lineTo(500f, 590f)
                lineTo(500f, 210f)
                lineTo(460f, 210f)
                lineTo(460f, 590f)
                close()
                moveTo(570f, 510f)
                lineTo(610f, 510f)
                lineTo(610f, 290f)
                lineTo(570f, 290f)
                lineTo(570f, 510f)
                close()
                moveTo(670f, 430f)
                lineTo(710f, 430f)
                lineTo(710f, 370f)
                lineTo(670f, 370f)
                lineTo(670f, 430f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _VoiceChat!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceChat: ImageVector? = null
