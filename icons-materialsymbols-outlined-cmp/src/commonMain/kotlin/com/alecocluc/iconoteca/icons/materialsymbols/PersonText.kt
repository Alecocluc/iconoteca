package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PersonText: ImageVector
    get() {
        if (_PersonText != null) {
            return _PersonText!!
        }
        _PersonText = ImageVector.Builder(
            name = "PersonText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 720f)
                lineTo(680f, 660f)
                lineTo(880f, 660f)
                lineTo(880f, 720f)
                lineTo(680f, 720f)
                close()
                moveTo(600f, 510f)
                lineTo(600f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(600f, 510f)
                close()
                moveTo(520f, 300f)
                lineTo(520f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 300f)
                lineTo(520f, 300f)
                close()
                moveTo(235.5f, 442.5f)
                quadTo(202f, 409f, 202f, 358f)
                quadTo(202f, 307f, 235.5f, 273.5f)
                quadTo(269f, 240f, 320f, 240f)
                quadTo(371f, 240f, 404.5f, 273.5f)
                quadTo(438f, 307f, 438f, 358f)
                quadTo(438f, 409f, 404.5f, 442.5f)
                quadTo(371f, 476f, 320f, 476f)
                quadTo(269f, 476f, 235.5f, 442.5f)
                close()
                moveTo(80f, 720f)
                lineTo(80f, 654f)
                quadTo(80f, 635f, 89f, 618f)
                quadTo(98f, 601f, 113f, 594f)
                quadTo(158f, 562f, 211.5f, 546.5f)
                quadTo(265f, 531f, 320f, 531f)
                quadTo(375f, 531f, 428f, 548f)
                quadTo(481f, 565f, 527f, 594f)
                quadTo(541f, 604f, 550.5f, 619.5f)
                quadTo(560f, 635f, 560f, 654f)
                lineTo(560f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(224.5f, 607f)
                quadTo(173f, 623f, 135f, 649f)
                lineTo(135f, 660f)
                lineTo(505f, 660f)
                lineTo(505f, 649f)
                quadTo(466f, 623f, 415f, 607f)
                quadTo(364f, 591f, 320f, 591f)
                quadTo(276f, 591f, 224.5f, 607f)
                close()
                moveTo(362f, 400f)
                quadTo(378f, 384f, 378f, 358f)
                quadTo(378f, 332f, 362f, 316f)
                quadTo(346f, 300f, 320f, 300f)
                quadTo(294f, 300f, 278f, 316f)
                quadTo(262f, 332f, 262f, 358f)
                quadTo(262f, 384f, 278f, 400f)
                quadTo(294f, 416f, 320f, 416f)
                quadTo(346f, 416f, 362f, 400f)
                close()
                moveTo(320f, 358f)
                close()
                moveTo(320f, 660f)
                close()
            }
        }.build()
        return _PersonText!!
    }

@Suppress("ObjectPropertyName")
private var _PersonText: ImageVector? = null
