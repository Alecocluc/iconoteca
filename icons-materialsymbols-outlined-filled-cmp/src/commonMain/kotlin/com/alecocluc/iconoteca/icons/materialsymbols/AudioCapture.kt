package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AudioCapture: ImageVector
    get() {
        if (_AudioCapture != null) {
            return _AudioCapture!!
        }
        _AudioCapture = ImageVector.Builder(
            name = "AudioCapture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 871f)
                lineTo(80f, 491f)
                lineTo(140f, 491f)
                lineTo(140f, 724f)
                lineTo(203f, 660f)
                lineTo(304f, 660f)
                lineTo(304f, 720f)
                lineTo(229.33f, 720f)
                lineTo(80f, 871f)
                close()
                moveTo(655f, 720f)
                lineTo(655f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 492f)
                lineTo(880f, 492f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(655f, 720f)
                close()
                moveTo(450f, 603f)
                lineTo(450f, 206f)
                lineTo(510f, 206f)
                lineTo(510f, 603f)
                lineTo(450f, 603f)
                close()
                moveTo(285f, 519f)
                lineTo(285f, 290f)
                lineTo(345f, 290f)
                lineTo(345f, 519f)
                lineTo(285f, 519f)
                close()
                moveTo(614f, 476f)
                lineTo(614f, 332f)
                lineTo(674f, 332f)
                lineTo(674f, 476f)
                lineTo(614f, 476f)
                close()
                moveTo(80f, 308f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(304f, 80f)
                lineTo(304f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 308f)
                lineTo(80f, 308f)
                close()
                moveTo(820f, 308f)
                lineTo(820f, 140f)
                lineTo(655f, 140f)
                lineTo(655f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 308f)
                lineTo(820f, 308f)
                close()
            }
        }.build()
        return _AudioCapture!!
    }

@Suppress("ObjectPropertyName")
private var _AudioCapture: ImageVector? = null
