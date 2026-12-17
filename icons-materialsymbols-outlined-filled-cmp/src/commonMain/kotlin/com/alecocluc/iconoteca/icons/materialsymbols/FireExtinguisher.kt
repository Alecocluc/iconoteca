package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FireExtinguisher: ImageVector
    get() {
        if (_FireExtinguisher != null) {
            return _FireExtinguisher!!
        }
        _FireExtinguisher = ImageVector.Builder(
            name = "FireExtinguisher",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 656f)
                lineTo(280f, 510f)
                lineTo(680f, 510f)
                lineTo(680f, 656f)
                lineTo(280f, 656f)
                close()
                moveTo(518.5f, 232.5f)
                quadTo(534f, 217f, 534f, 194f)
                quadTo(534f, 171f, 518.5f, 155.5f)
                quadTo(503f, 140f, 480f, 140f)
                quadTo(457f, 140f, 441.5f, 155.5f)
                quadTo(426f, 171f, 426f, 194f)
                quadTo(426f, 217f, 441.5f, 232.5f)
                quadTo(457f, 248f, 480f, 248f)
                quadTo(503f, 248f, 518.5f, 232.5f)
                close()
                moveTo(282f, 450f)
                quadTo(290f, 393f, 327f, 350f)
                quadTo(364f, 307f, 418f, 290f)
                quadTo(404f, 281f, 393f, 268f)
                quadTo(382f, 255f, 375f, 239f)
                lineTo(210f, 206f)
                lineTo(210f, 182f)
                lineTo(375f, 149f)
                quadTo(388f, 118f, 416.5f, 99f)
                quadTo(445f, 80f, 480f, 80f)
                quadTo(503f, 80f, 523f, 88.5f)
                quadTo(543f, 97f, 559f, 112f)
                lineTo(710f, 82f)
                lineTo(710f, 306f)
                lineTo(559f, 276f)
                quadTo(555f, 280f, 551f, 283.5f)
                quadTo(547f, 287f, 542f, 290f)
                quadTo(596f, 307f, 633f, 350f)
                quadTo(670f, 393f, 678f, 450f)
                lineTo(282f, 450f)
                close()
                moveTo(340f, 880f)
                quadTo(316f, 880f, 298f, 862f)
                quadTo(280f, 844f, 280f, 820f)
                lineTo(280f, 716f)
                lineTo(680f, 716f)
                lineTo(680f, 820f)
                quadTo(680f, 844f, 662f, 862f)
                quadTo(644f, 880f, 620f, 880f)
                lineTo(340f, 880f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
