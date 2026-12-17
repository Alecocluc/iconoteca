package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HumidityIndoor: ImageVector
    get() {
        if (_HumidityIndoor != null) {
            return _HumidityIndoor!!
        }
        _HumidityIndoor = ImageVector.Builder(
            name = "HumidityIndoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 660f)
                quadTo(547f, 660f, 593.5f, 614f)
                quadTo(640f, 568f, 640f, 502f)
                quadTo(640f, 470f, 628f, 441.5f)
                quadTo(616f, 413f, 593f, 391f)
                lineTo(501f, 301f)
                quadTo(492f, 293f, 480f, 293f)
                quadTo(468f, 293f, 459f, 301f)
                lineTo(367f, 391f)
                quadTo(344f, 413f, 332f, 441.5f)
                quadTo(320f, 470f, 320f, 502f)
                quadTo(320f, 568f, 367.5f, 614f)
                quadTo(415f, 660f, 481f, 660f)
                close()
                moveTo(380f, 500f)
                quadTo(380f, 481f, 387.57f, 464.49f)
                quadTo(395.13f, 447.97f, 409f, 434f)
                lineTo(480f, 364f)
                lineTo(551.25f, 434.21f)
                quadTo(565f, 448f, 572.5f, 464.49f)
                quadTo(580f, 480.98f, 580f, 500f)
                lineTo(380f, 500f)
                close()
                moveTo(220f, 800f)
                quadTo(195.25f, 800f, 177.63f, 782.37f)
                quadTo(160f, 764.75f, 160f, 740f)
                lineTo(160f, 350f)
                quadTo(160f, 335.75f, 166.38f, 323f)
                quadTo(172.75f, 310.25f, 184f, 302f)
                lineTo(444f, 107f)
                quadTo(459.68f, 95f, 479.84f, 95f)
                quadTo(500f, 95f, 516f, 107f)
                lineTo(776f, 302f)
                quadTo(787.25f, 310.25f, 793.63f, 323f)
                quadTo(800f, 335.75f, 800f, 350f)
                lineTo(800f, 740f)
                quadTo(800f, 764.75f, 782.38f, 782.37f)
                quadTo(764.75f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 346f)
                lineTo(480f, 157f)
                lineTo(220f, 346f)
                lineTo(220f, 740f)
                close()
                moveTo(480f, 448f)
                close()
            }
        }.build()
        return _HumidityIndoor!!
    }

@Suppress("ObjectPropertyName")
private var _HumidityIndoor: ImageVector? = null
