package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotationDown: ImageVector
    get() {
        if (_TextRotationDown != null) {
            return _TextRotationDown!!
        }
        _TextRotationDown = ImageVector.Builder(
            name = "TextRotationDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 726f)
                lineTo(287f, 695f)
                quadTo(296f, 686f, 308f, 686f)
                quadTo(320f, 686f, 329f, 695f)
                quadTo(338f, 704f, 338f, 716f)
                quadTo(338f, 728f, 329f, 737f)
                lineTo(247f, 819f)
                quadTo(238f, 828f, 226f, 828f)
                quadTo(214f, 828f, 205f, 819f)
                lineTo(122f, 738f)
                quadTo(113f, 729f, 113.5f, 716.5f)
                quadTo(114f, 704f, 123f, 695f)
                quadTo(132f, 687f, 144f, 686.5f)
                quadTo(156f, 686f, 165f, 695f)
                lineTo(196f, 726f)
                lineTo(196f, 190f)
                quadTo(196f, 177f, 204.5f, 168.5f)
                quadTo(213f, 160f, 226f, 160f)
                quadTo(239f, 160f, 247.5f, 168.5f)
                quadTo(256f, 177f, 256f, 190f)
                lineTo(256f, 726f)
                close()
                moveTo(508f, 583f)
                lineTo(508f, 377f)
                lineTo(417f, 344f)
                quadTo(409f, 341f, 404.5f, 334.5f)
                quadTo(400f, 328f, 400f, 320f)
                quadTo(400f, 306f, 411f, 298.5f)
                quadTo(422f, 291f, 435f, 296f)
                lineTo(820f, 440f)
                quadTo(829f, 443f, 834.5f, 450.5f)
                quadTo(840f, 458f, 840f, 468f)
                lineTo(840f, 492f)
                quadTo(840f, 502f, 834.5f, 509.5f)
                quadTo(829f, 517f, 820f, 521f)
                lineTo(434f, 664f)
                quadTo(421f, 669f, 410.5f, 661.5f)
                quadTo(400f, 654f, 400f, 640f)
                quadTo(400f, 632f, 404.5f, 625.5f)
                quadTo(409f, 619f, 417f, 616f)
                lineTo(508f, 583f)
                close()
                moveTo(555f, 566f)
                lineTo(788f, 482f)
                lineTo(788f, 478f)
                lineTo(555f, 394f)
                lineTo(555f, 566f)
                close()
            }
        }.build()
        return _TextRotationDown!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationDown: ImageVector? = null
