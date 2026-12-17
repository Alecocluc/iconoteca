package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VoiceChatOff: ImageVector
    get() {
        if (_VoiceChatOff != null) {
            return _VoiceChatOff!!
        }
        _VoiceChatOff = ImageVector.Builder(
            name = "VoiceChatOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(860f, 932f)
                lineTo(648f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                lineTo(80f, 152f)
                lineTo(56f, 128f)
                lineTo(97f, 84f)
                lineTo(903f, 890f)
                lineTo(860f, 932f)
                close()
                moveTo(670f, 430f)
                lineTo(710f, 430f)
                lineTo(710f, 370f)
                lineTo(670f, 370f)
                lineTo(670f, 430f)
                close()
                moveTo(819f, 720f)
                lineTo(610f, 511f)
                lineTo(610f, 290f)
                lineTo(570f, 290f)
                lineTo(570f, 471f)
                lineTo(500f, 401f)
                lineTo(500f, 210f)
                lineTo(460f, 210f)
                lineTo(460f, 362f)
                lineTo(178f, 80f)
                lineTo(820f, 80f)
                quadTo(843f, 80f, 861.5f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 683f, 862.5f, 701.5f)
                quadTo(845f, 720f, 819f, 720f)
                close()
                moveTo(500f, 572f)
                lineTo(460f, 532f)
                lineTo(460f, 590f)
                lineTo(500f, 590f)
                lineTo(500f, 572f)
                close()
                moveTo(350f, 510f)
                lineTo(390f, 510f)
                lineTo(390f, 462f)
                lineTo(350f, 422f)
                lineTo(350f, 510f)
                close()
                moveTo(250f, 430f)
                lineTo(290f, 430f)
                lineTo(290f, 370f)
                lineTo(250f, 370f)
                lineTo(250f, 430f)
                close()
            }
        }.build()
        return _VoiceChatOff!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceChatOff: ImageVector? = null
