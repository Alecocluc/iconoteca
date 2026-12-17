package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BorderColor: ImageVector
    get() {
        if (_BorderColor != null) {
            return _BorderColor!!
        }
        _BorderColor = ImageVector.Builder(
            name = "BorderColor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 960f)
                lineTo(80f, 839f)
                lineTo(880f, 839f)
                lineTo(880f, 960f)
                lineTo(80f, 960f)
                close()
                moveTo(220f, 659f)
                lineTo(264f, 659f)
                lineTo(655f, 268f)
                lineTo(633f, 246f)
                lineTo(611f, 224f)
                lineTo(220f, 615f)
                lineTo(220f, 659f)
                close()
                moveTo(160f, 719f)
                lineTo(160f, 591f)
                lineTo(654f, 97f)
                quadTo(663f, 88f, 674f, 84f)
                quadTo(685f, 80f, 696f, 80f)
                quadTo(707f, 80f, 718.5f, 84f)
                quadTo(730f, 88f, 738f, 97f)
                lineTo(782f, 141f)
                quadTo(791f, 149f, 795.5f, 160.5f)
                quadTo(800f, 172f, 800f, 183f)
                quadTo(800f, 194f, 795.5f, 205f)
                quadTo(791f, 216f, 782f, 225f)
                lineTo(288f, 719f)
                lineTo(160f, 719f)
                close()
                moveTo(736f, 182f)
                lineTo(695f, 141f)
                lineTo(736f, 182f)
                close()
                moveTo(655f, 268f)
                lineTo(633f, 246f)
                lineTo(611f, 224f)
                lineTo(655f, 268f)
                close()
            }
        }.build()
        return _BorderColor!!
    }

@Suppress("ObjectPropertyName")
private var _BorderColor: ImageVector? = null
