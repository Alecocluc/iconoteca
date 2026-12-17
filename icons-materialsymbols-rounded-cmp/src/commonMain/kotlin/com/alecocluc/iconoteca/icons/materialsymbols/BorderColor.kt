package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BorderColor: ImageVector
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
                moveTo(140f, 960f)
                quadTo(115.25f, 960f, 97.63f, 942.12f)
                quadTo(80f, 924.23f, 80f, 899.12f)
                quadTo(80f, 874f, 97.92f, 856.5f)
                quadTo(115.84f, 839f, 141f, 839f)
                lineTo(820f, 839f)
                quadTo(844.75f, 839f, 862.38f, 856.68f)
                quadTo(880f, 874.35f, 880f, 899.18f)
                quadTo(880f, 924f, 862.08f, 942f)
                quadTo(844.16f, 960f, 819f, 960f)
                lineTo(140f, 960f)
                close()
                moveTo(220f, 659f)
                lineTo(264f, 659f)
                lineTo(655f, 268f)
                lineTo(633f, 246f)
                lineTo(611f, 224f)
                lineTo(220f, 615f)
                lineTo(220f, 659f)
                close()
                moveTo(160f, 688.94f)
                lineTo(160f, 604.01f)
                quadTo(160f, 598f, 162f, 592.5f)
                quadTo(164f, 587f, 169f, 582f)
                lineTo(654f, 97f)
                quadTo(663f, 88f, 674f, 84f)
                quadTo(685f, 80f, 696f, 80f)
                quadTo(707f, 80f, 718.5f, 84f)
                quadTo(730f, 88f, 738f, 97f)
                lineTo(782f, 141f)
                quadTo(791f, 149f, 795.5f, 160.5f)
                quadTo(800f, 172f, 800f, 183.35f)
                quadTo(800f, 194f, 795.7f, 204.96f)
                quadTo(791.39f, 215.93f, 782f, 225f)
                lineTo(297f, 710f)
                quadTo(292f, 715f, 286.78f, 717f)
                quadTo(281.57f, 719f, 276f, 719f)
                lineTo(190.33f, 719f)
                quadTo(177.44f, 719f, 168.72f, 710.36f)
                quadTo(160f, 701.71f, 160f, 688.94f)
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
