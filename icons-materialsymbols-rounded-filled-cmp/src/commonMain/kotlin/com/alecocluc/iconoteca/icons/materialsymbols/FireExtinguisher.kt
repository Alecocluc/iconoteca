package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FireExtinguisher: ImageVector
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
                moveTo(480f, 248f)
                quadTo(502f, 248f, 518f, 232.5f)
                quadTo(534f, 217f, 534f, 194f)
                quadTo(534f, 172f, 518f, 156f)
                quadTo(502f, 140f, 480f, 140f)
                quadTo(457f, 140f, 441.5f, 156f)
                quadTo(426f, 172f, 426f, 194f)
                quadTo(426f, 217f, 441.5f, 232.5f)
                quadTo(457f, 248f, 480f, 248f)
                close()
                moveTo(282f, 450f)
                quadTo(290f, 393f, 327f, 350f)
                quadTo(364f, 307f, 418f, 290f)
                quadTo(404f, 281f, 393f, 268f)
                quadTo(382f, 255f, 375f, 239f)
                lineTo(219f, 208f)
                quadTo(214f, 207f, 212f, 204f)
                quadTo(210f, 201f, 210f, 197f)
                lineTo(210f, 192f)
                quadTo(210f, 188f, 212f, 185f)
                quadTo(214f, 182f, 219f, 181f)
                lineTo(375f, 150f)
                quadTo(388f, 119f, 416f, 99.5f)
                quadTo(444f, 80f, 480f, 80f)
                quadTo(503f, 80f, 523f, 89f)
                quadTo(543f, 98f, 559f, 113f)
                lineTo(674f, 90f)
                quadTo(688f, 87f, 699f, 96f)
                quadTo(710f, 105f, 710f, 119f)
                lineTo(710f, 270f)
                quadTo(710f, 284f, 699f, 293f)
                quadTo(688f, 302f, 674f, 299f)
                lineTo(559f, 276f)
                quadTo(555f, 280f, 550.5f, 283.5f)
                quadTo(546f, 287f, 541f, 290f)
                quadTo(595f, 307f, 632f, 350f)
                quadTo(669f, 393f, 677f, 450f)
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
