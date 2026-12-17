package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DeviceBand: ImageVector
    get() {
        if (_DeviceBand != null) {
            return _DeviceBand!!
        }
        _DeviceBand = ImageVector.Builder(
            name = "DeviceBand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(383f, 880f)
                quadTo(359f, 880f, 341f, 862f)
                quadTo(323f, 844f, 323f, 820f)
                lineTo(323f, 346f)
                lineTo(313f, 346f)
                quadTo(301f, 346f, 292f, 337f)
                quadTo(283f, 328f, 283f, 316f)
                lineTo(283f, 274f)
                quadTo(283f, 262f, 292f, 253f)
                quadTo(301f, 244f, 313f, 244f)
                lineTo(323f, 244f)
                lineTo(323f, 140f)
                quadTo(323f, 116f, 341f, 98f)
                quadTo(359f, 80f, 383f, 80f)
                lineTo(578f, 80f)
                quadTo(602f, 80f, 620f, 98f)
                quadTo(638f, 116f, 638f, 140f)
                lineTo(638f, 244f)
                lineTo(649f, 244f)
                quadTo(661.75f, 244f, 670.38f, 253f)
                quadTo(679f, 262f, 679f, 274f)
                lineTo(679f, 316f)
                quadTo(679f, 328f, 670.38f, 337f)
                quadTo(661.75f, 346f, 649f, 346f)
                lineTo(638f, 346f)
                lineTo(638f, 820f)
                quadTo(638f, 844f, 620f, 862f)
                quadTo(602f, 880f, 578f, 880f)
                lineTo(383f, 880f)
                close()
                moveTo(383f, 325f)
                lineTo(383f, 820f)
                lineTo(578f, 820f)
                lineTo(578f, 325f)
                lineTo(383f, 325f)
                close()
                moveTo(383f, 265f)
                lineTo(578f, 265f)
                lineTo(578f, 140f)
                lineTo(383f, 140f)
                lineTo(383f, 265f)
                close()
                moveTo(383f, 325f)
                lineTo(578f, 325f)
                lineTo(383f, 325f)
                close()
                moveTo(383f, 265f)
                lineTo(578f, 265f)
                lineTo(383f, 265f)
                close()
            }
        }.build()
        return _DeviceBand!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceBand: ImageVector? = null
