package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TouchApp: ImageVector
    get() {
        if (_TouchApp != null) {
            return _TouchApp!!
        }
        _TouchApp = ImageVector.Builder(
            name = "TouchApp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 880f)
                lineTo(381f, 880f)
                lineTo(127f, 557f)
                lineTo(179f, 500f)
                lineTo(320f, 575f)
                lineTo(320f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 675f)
                lineTo(236f, 598f)
                lineTo(411f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 500f)
                lineTo(460f, 500f)
                lineTo(460f, 440f)
                lineTo(800f, 440f)
                lineTo(800f, 880f)
                close()
                moveTo(203f, 295f)
                quadTo(191.93f, 276.25f, 185.96f, 254.51f)
                quadTo(180f, 232.77f, 180f, 209.75f)
                quadTo(180f, 139f, 229.5f, 89.5f)
                quadTo(279f, 40f, 350f, 40f)
                quadTo(421f, 40f, 470.5f, 89.74f)
                quadTo(520f, 139.48f, 520f, 210.04f)
                quadTo(520f, 233f, 514.04f, 254.66f)
                quadTo(508.07f, 276.32f, 497f, 295f)
                lineTo(445f, 265f)
                quadTo(452f, 253f, 456f, 239f)
                quadTo(460f, 225f, 460f, 209.52f)
                quadTo(460f, 164f, 427.88f, 132f)
                quadTo(395.76f, 100f, 349.88f, 100f)
                quadTo(304f, 100f, 272f, 132.08f)
                quadTo(240f, 164.17f, 240f, 210f)
                quadTo(240f, 225f, 244f, 239f)
                quadTo(248f, 253f, 255f, 265f)
                lineTo(203f, 295f)
                close()
                moveTo(575f, 660f)
                close()
            }
        }.build()
        return _TouchApp!!
    }

@Suppress("ObjectPropertyName")
private var _TouchApp: ImageVector? = null
