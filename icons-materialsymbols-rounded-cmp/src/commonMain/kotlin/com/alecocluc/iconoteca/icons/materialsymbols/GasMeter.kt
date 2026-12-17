package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GasMeter: ImageVector
    get() {
        if (_GasMeter != null) {
            return _GasMeter!!
        }
        _GasMeter = ImageVector.Builder(
            name = "GasMeter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 880f)
                quadTo(254f, 880f, 207f, 833f)
                quadTo(160f, 786f, 160f, 720f)
                lineTo(160f, 320f)
                quadTo(160f, 254f, 207f, 207f)
                quadTo(254f, 160f, 320f, 160f)
                lineTo(370f, 160f)
                lineTo(370f, 110f)
                quadTo(370f, 97f, 378.5f, 88.5f)
                quadTo(387f, 80f, 400f, 80f)
                quadTo(413f, 80f, 421.5f, 88.5f)
                quadTo(430f, 97f, 430f, 110f)
                lineTo(430f, 160f)
                lineTo(530f, 160f)
                lineTo(530f, 110f)
                quadTo(530f, 97f, 538.5f, 88.5f)
                quadTo(547f, 80f, 560f, 80f)
                quadTo(573f, 80f, 581.5f, 88.5f)
                quadTo(590f, 97f, 590f, 110f)
                lineTo(590f, 160f)
                lineTo(640f, 160f)
                quadTo(706f, 160f, 753f, 207f)
                quadTo(800f, 254f, 800f, 320f)
                lineTo(800f, 720f)
                quadTo(800f, 786f, 753f, 833f)
                quadTo(706f, 880f, 640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(320f, 820f)
                lineTo(640f, 820f)
                quadTo(682f, 820f, 711f, 791f)
                quadTo(740f, 762f, 740f, 720f)
                lineTo(740f, 320f)
                quadTo(740f, 278f, 711f, 249f)
                quadTo(682f, 220f, 640f, 220f)
                lineTo(320f, 220f)
                quadTo(278f, 220f, 249f, 249f)
                quadTo(220f, 278f, 220f, 320f)
                lineTo(220f, 720f)
                quadTo(220f, 762f, 249f, 791f)
                quadTo(278f, 820f, 320f, 820f)
                close()
                moveTo(350f, 380f)
                lineTo(610f, 380f)
                quadTo(623f, 380f, 631.5f, 371.5f)
                quadTo(640f, 363f, 640f, 350f)
                quadTo(640f, 337f, 631.5f, 328.5f)
                quadTo(623f, 320f, 610f, 320f)
                lineTo(350f, 320f)
                quadTo(337f, 320f, 328.5f, 328.5f)
                quadTo(320f, 337f, 320f, 350f)
                quadTo(320f, 363f, 328.5f, 371.5f)
                quadTo(337f, 380f, 350f, 380f)
                close()
                moveTo(480f, 695f)
                quadTo(513f, 695f, 536.5f, 671.5f)
                quadTo(560f, 648f, 560f, 616f)
                quadTo(560f, 603f, 557f, 593f)
                quadTo(554f, 583f, 545f, 571f)
                lineTo(497f, 515f)
                quadTo(490f, 507f, 480f, 507f)
                quadTo(470f, 507f, 463f, 515f)
                lineTo(415f, 571f)
                quadTo(406f, 583f, 403f, 592.5f)
                quadTo(400f, 602f, 400f, 616f)
                quadTo(400f, 648f, 423.5f, 671.5f)
                quadTo(447f, 695f, 480f, 695f)
                close()
                moveTo(220f, 220f)
                lineTo(220f, 820f)
                lineTo(220f, 220f)
                close()
            }
        }.build()
        return _GasMeter!!
    }

@Suppress("ObjectPropertyName")
private var _GasMeter: ImageVector? = null
