package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GasMeter: ImageVector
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
                quadTo(370f, 97.25f, 378.68f, 88.62f)
                quadTo(387.35f, 80f, 400.18f, 80f)
                quadTo(413f, 80f, 421.5f, 88.62f)
                quadTo(430f, 97.25f, 430f, 110f)
                lineTo(430f, 160f)
                lineTo(530f, 160f)
                lineTo(530f, 110f)
                quadTo(530f, 97.25f, 538.68f, 88.62f)
                quadTo(547.35f, 80f, 560.18f, 80f)
                quadTo(573f, 80f, 581.5f, 88.62f)
                quadTo(590f, 97.25f, 590f, 110f)
                lineTo(590f, 160f)
                lineTo(640f, 160f)
                quadTo(706f, 160f, 753f, 207f)
                quadTo(800f, 254f, 800f, 320f)
                lineTo(800f, 720f)
                quadTo(800f, 786f, 753f, 833f)
                quadTo(706f, 880f, 640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(350f, 380f)
                lineTo(610f, 380f)
                quadTo(622.75f, 380f, 631.38f, 371.32f)
                quadTo(640f, 362.65f, 640f, 349.82f)
                quadTo(640f, 337f, 631.38f, 328.5f)
                quadTo(622.75f, 320f, 610f, 320f)
                lineTo(350f, 320f)
                quadTo(337.25f, 320f, 328.63f, 328.68f)
                quadTo(320f, 337.35f, 320f, 350.18f)
                quadTo(320f, 363f, 328.63f, 371.5f)
                quadTo(337.25f, 380f, 350f, 380f)
                close()
                moveTo(480f, 695f)
                quadTo(513f, 695f, 536.5f, 671.5f)
                quadTo(560f, 648f, 560f, 616.19f)
                quadTo(560f, 603f, 557f, 593f)
                quadTo(554f, 583f, 545f, 571f)
                lineTo(497f, 515f)
                quadTo(490.43f, 507f, 480.22f, 507f)
                quadTo(470f, 507f, 463f, 515f)
                lineTo(415f, 571f)
                quadTo(406f, 583f, 403f, 592.49f)
                quadTo(400f, 601.98f, 400f, 616f)
                quadTo(400f, 648f, 423.5f, 671.5f)
                quadTo(447f, 695f, 480f, 695f)
                close()
            }
        }.build()
        return _GasMeter!!
    }

@Suppress("ObjectPropertyName")
private var _GasMeter: ImageVector? = null
