package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VerifiedUser: ImageVector
    get() {
        if (_VerifiedUser != null) {
            return _VerifiedUser!!
        }
        _VerifiedUser = ImageVector.Builder(
            name = "VerifiedUser",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(439f, 527f)
                lineTo(360f, 448f)
                quadTo(351f, 439f, 338f, 439f)
                quadTo(325f, 439f, 316f, 448f)
                quadTo(307f, 457f, 307f, 469.83f)
                quadTo(307f, 482.67f, 316f, 492f)
                lineTo(415f, 592f)
                quadTo(424f, 601f, 436f, 601f)
                quadTo(448f, 601f, 457f, 592f)
                lineTo(643f, 406f)
                quadTo(652f, 396.93f, 652f, 384.47f)
                quadTo(652f, 372f, 643.5f, 364f)
                quadTo(635f, 356f, 622f, 356.5f)
                quadTo(609f, 357f, 601f, 365f)
                lineTo(439f, 527f)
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
        return _VerifiedUser!!
    }

@Suppress("ObjectPropertyName")
private var _VerifiedUser: ImageVector? = null
