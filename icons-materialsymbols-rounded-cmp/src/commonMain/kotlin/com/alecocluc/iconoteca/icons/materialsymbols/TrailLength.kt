package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TrailLength: ImageVector
    get() {
        if (_TrailLength != null) {
            return _TrailLength!!
        }
        _TrailLength = ImageVector.Builder(
            name = "TrailLength",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 680f)
                quadTo(287.25f, 680f, 278.63f, 671.32f)
                quadTo(270f, 662.65f, 270f, 649.82f)
                quadTo(270f, 637f, 278.63f, 628.5f)
                quadTo(287.25f, 620f, 300f, 620f)
                lineTo(537f, 620f)
                quadTo(516f, 599f, 501f, 569f)
                quadTo(486f, 539f, 482f, 510f)
                lineTo(380f, 510f)
                quadTo(367.25f, 510f, 358.63f, 501.32f)
                quadTo(350f, 492.65f, 350f, 479.82f)
                quadTo(350f, 467f, 358.63f, 458.5f)
                quadTo(367.25f, 450f, 380f, 450f)
                lineTo(482f, 450f)
                quadTo(486f, 422f, 500.5f, 392.5f)
                quadTo(515f, 363f, 537f, 340f)
                lineTo(150f, 340f)
                quadTo(137.25f, 340f, 128.63f, 331.32f)
                quadTo(120f, 322.65f, 120f, 309.82f)
                quadTo(120f, 297f, 128.63f, 288.5f)
                quadTo(137.25f, 280f, 150f, 280f)
                lineTo(680f, 280f)
                quadTo(763f, 280f, 821.5f, 338.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 821.5f, 621.5f)
                quadTo(763f, 680f, 680f, 680f)
                lineTo(300f, 680f)
                close()
                moveTo(679.76f, 620f)
                quadTo(738f, 620f, 779f, 579.24f)
                quadTo(820f, 538.47f, 820f, 480.24f)
                quadTo(820f, 422f, 779.24f, 381f)
                quadTo(738.47f, 340f, 680.24f, 340f)
                quadTo(622f, 340f, 581f, 380.76f)
                quadTo(540f, 421.53f, 540f, 479.76f)
                quadTo(540f, 538f, 580.76f, 579f)
                quadTo(621.53f, 620f, 679.76f, 620f)
                close()
                moveTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(290f, 450f)
                quadTo(302.75f, 450f, 311.38f, 458.68f)
                quadTo(320f, 467.35f, 320f, 480.18f)
                quadTo(320f, 493f, 311.38f, 501.5f)
                quadTo(302.75f, 510f, 290f, 510f)
                lineTo(110f, 510f)
                close()
                moveTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.32f)
                quadTo(120f, 662.65f, 120f, 649.82f)
                quadTo(120f, 637f, 128.63f, 628.5f)
                quadTo(137.25f, 620f, 150f, 620f)
                lineTo(210f, 620f)
                quadTo(222.75f, 620f, 231.38f, 628.68f)
                quadTo(240f, 637.35f, 240f, 650.18f)
                quadTo(240f, 663f, 231.38f, 671.5f)
                quadTo(222.75f, 680f, 210f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(680f, 480f)
                close()
            }
        }.build()
        return _TrailLength!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLength: ImageVector? = null
