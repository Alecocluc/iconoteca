package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShieldMoon: ImageVector
    get() {
        if (_ShieldMoon != null) {
            return _ShieldMoon!!
        }
        _ShieldMoon = ImageVector.Builder(
            name = "ShieldMoon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501f, 630f)
                quadTo(535.58f, 630f, 568.79f, 615.5f)
                quadTo(602f, 601f, 628f, 573f)
                quadTo(634f, 566f, 633.5f, 562f)
                quadTo(633f, 558f, 624f, 556f)
                quadTo(585f, 548f, 550f, 524.5f)
                quadTo(515f, 501f, 492.25f, 463.03f)
                quadTo(470.58f, 427.12f, 466.79f, 385.56f)
                quadTo(463f, 344f, 477f, 305f)
                quadTo(480f, 296f, 476f, 293f)
                quadTo(472f, 290f, 462.1f, 292.13f)
                quadTo(400f, 306f, 364.5f, 354.5f)
                quadTo(329f, 403f, 329f, 460f)
                quadTo(329f, 530.83f, 379f, 580.42f)
                quadTo(429f, 630f, 501f, 630f)
                close()
                moveTo(470.12f, 875f)
                quadTo(465.56f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 436.89f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 436.89f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494.44f, 874f, 489.88f, 875f)
                quadTo(485.32f, 876f, 480f, 876f)
                quadTo(474.68f, 876f, 470.12f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ShieldMoon!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldMoon: ImageVector? = null
