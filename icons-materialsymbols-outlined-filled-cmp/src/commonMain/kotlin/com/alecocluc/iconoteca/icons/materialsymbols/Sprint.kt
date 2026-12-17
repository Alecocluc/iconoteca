package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Sprint: ImageVector
    get() {
        if (_Sprint != null) {
            return _Sprint!!
        }
        _Sprint = ImageVector.Builder(
            name = "Sprint",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 800f)
                lineTo(174f, 758f)
                lineTo(582f, 350f)
                lineTo(440f, 350f)
                lineTo(440f, 430f)
                lineTo(380f, 430f)
                lineTo(380f, 290f)
                lineTo(603f, 290f)
                quadTo(617f, 290f, 630f, 295f)
                quadTo(643f, 300f, 653f, 310f)
                lineTo(773f, 429f)
                quadTo(802f, 458f, 840f, 473f)
                quadTo(878f, 488f, 920f, 490f)
                lineTo(920f, 550f)
                quadTo(868f, 548f, 820f, 530.5f)
                quadTo(772f, 513f, 736f, 476f)
                lineTo(690f, 430f)
                lineTo(576f, 544f)
                lineTo(662f, 630f)
                lineTo(418f, 771f)
                lineTo(388f, 719f)
                lineTo(564f, 617f)
                lineTo(482f, 535f)
                lineTo(216f, 800f)
                close()
                moveTo(120f, 520f)
                lineTo(120f, 460f)
                lineTo(320f, 460f)
                lineTo(320f, 520f)
                lineTo(120f, 520f)
                close()
                moveTo(40f, 390f)
                lineTo(40f, 330f)
                lineTo(240f, 330f)
                lineTo(240f, 390f)
                lineTo(40f, 390f)
                close()
                moveTo(790f, 310f)
                quadTo(761f, 310f, 740.5f, 289.5f)
                quadTo(720f, 269f, 720f, 240f)
                quadTo(720f, 211f, 740.5f, 190.5f)
                quadTo(761f, 170f, 790f, 170f)
                quadTo(819f, 170f, 839.5f, 190.5f)
                quadTo(860f, 211f, 860f, 240f)
                quadTo(860f, 269f, 839.5f, 289.5f)
                quadTo(819f, 310f, 790f, 310f)
                close()
                moveTo(120f, 260f)
                lineTo(120f, 200f)
                lineTo(320f, 200f)
                lineTo(320f, 260f)
                lineTo(120f, 260f)
                close()
            }
        }.build()
        return _Sprint!!
    }

@Suppress("ObjectPropertyName")
private var _Sprint: ImageVector? = null
