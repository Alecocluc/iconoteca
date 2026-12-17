package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShieldWithHouse: ImageVector
    get() {
        if (_ShieldWithHouse != null) {
            return _ShieldWithHouse!!
        }
        _ShieldWithHouse = ImageVector.Builder(
            name = "ShieldWithHouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 368f)
                lineTo(236f, 558f)
                quadTo(258f, 630f, 303.5f, 688.5f)
                quadTo(349f, 747f, 410f, 784f)
                lineTo(410f, 640f)
                quadTo(410f, 627.25f, 418.63f, 618.62f)
                quadTo(427.25f, 610f, 440f, 610f)
                lineTo(520f, 610f)
                quadTo(532.75f, 610f, 541.38f, 618.62f)
                quadTo(550f, 627.25f, 550f, 640f)
                lineTo(550f, 784f)
                quadTo(611f, 747f, 656.5f, 688.5f)
                quadTo(702f, 630f, 724f, 558f)
                lineTo(480f, 368f)
                close()
                moveTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 449.65f, 221f, 464.82f)
                quadTo(222f, 480f, 224f, 493f)
                lineTo(480f, 293f)
                lineTo(736f, 493f)
                quadTo(738f, 480f, 739f, 464.82f)
                quadTo(740f, 449.65f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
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
            }
        }.build()
        return _ShieldWithHouse!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHouse: ImageVector? = null
