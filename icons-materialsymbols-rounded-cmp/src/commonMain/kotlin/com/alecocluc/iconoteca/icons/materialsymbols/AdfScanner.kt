package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AdfScanner: ImageVector
    get() {
        if (_AdfScanner != null) {
            return _AdfScanner!!
        }
        _AdfScanner = ImageVector.Builder(
            name = "AdfScanner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 740f)
                lineTo(80f, 582f)
                quadTo(80f, 537f, 107.5f, 509.5f)
                quadTo(135f, 482f, 180f, 482f)
                lineTo(242f, 482f)
                lineTo(242f, 220f)
                quadTo(242f, 195.25f, 259.63f, 177.62f)
                quadTo(277.25f, 160f, 302f, 160f)
                lineTo(658f, 160f)
                quadTo(682.75f, 160f, 700.38f, 177.62f)
                quadTo(718f, 195.25f, 718f, 220f)
                lineTo(718f, 482f)
                lineTo(780f, 482f)
                quadTo(825f, 482f, 852.5f, 509.5f)
                quadTo(880f, 537f, 880f, 582f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                close()
                moveTo(302f, 482f)
                lineTo(658f, 482f)
                lineTo(658f, 220f)
                lineTo(302f, 220f)
                lineTo(302f, 482f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 582f)
                quadTo(820f, 562f, 810f, 552f)
                quadTo(800f, 542f, 780f, 542f)
                lineTo(180f, 542f)
                quadTo(160f, 542f, 150f, 552f)
                quadTo(140f, 562f, 140f, 582f)
                lineTo(140f, 740f)
                close()
                moveTo(739.18f, 637f)
                quadTo(752f, 637f, 760.5f, 628.32f)
                quadTo(769f, 619.65f, 769f, 606.82f)
                quadTo(769f, 594f, 760.32f, 585.5f)
                quadTo(751.65f, 577f, 738.82f, 577f)
                quadTo(726f, 577f, 717.5f, 585.68f)
                quadTo(709f, 594.35f, 709f, 607.18f)
                quadTo(709f, 620f, 717.68f, 628.5f)
                quadTo(726.35f, 637f, 739.18f, 637f)
                close()
                moveTo(140f, 542f)
                lineTo(820f, 542f)
                lineTo(140f, 542f)
                close()
            }
        }.build()
        return _AdfScanner!!
    }

@Suppress("ObjectPropertyName")
private var _AdfScanner: ImageVector? = null
