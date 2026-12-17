package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Museum: ImageVector
    get() {
        if (_Museum != null) {
            return _Museum!!
        }
        _Museum = ImageVector.Builder(
            name = "Museum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(163f, 820f)
                lineTo(163f, 409f)
                lineTo(109f, 409f)
                quadTo(96.65f, 409f, 88.32f, 400f)
                quadTo(80f, 391f, 80f, 379f)
                quadTo(80f, 370.69f, 83.67f, 363.77f)
                quadTo(87.33f, 356.85f, 94f, 352f)
                lineTo(445f, 104f)
                quadTo(453f, 99f, 461.81f, 96f)
                quadTo(470.62f, 93f, 479.81f, 93f)
                quadTo(489f, 93f, 498f, 96f)
                quadTo(507f, 99f, 515f, 104f)
                lineTo(866f, 352f)
                quadTo(872.67f, 356.9f, 876.33f, 364.25f)
                quadTo(880f, 371.6f, 880f, 380f)
                quadTo(880f, 392.35f, 871.68f, 400.68f)
                quadTo(863.35f, 409f, 851f, 409f)
                lineTo(798f, 409f)
                lineTo(798f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(738f, 820f)
                lineTo(738f, 335f)
                lineTo(480f, 154f)
                lineTo(223f, 335f)
                lineTo(223f, 820f)
                lineTo(738f, 820f)
                close()
                moveTo(494f, 653f)
                quadTo(500f, 650f, 505f, 643f)
                lineTo(577f, 535f)
                lineTo(577f, 689f)
                quadTo(577f, 701.75f, 585.68f, 710.37f)
                quadTo(594.35f, 719f, 607.18f, 719f)
                quadTo(620f, 719f, 628.5f, 710.37f)
                quadTo(637f, 701.75f, 637f, 689f)
                lineTo(637f, 472f)
                quadTo(637f, 460.55f, 629.23f, 452.77f)
                quadTo(621.45f, 445f, 610f, 445f)
                lineTo(586.6f, 445f)
                quadTo(580.14f, 445f, 574.09f, 448.2f)
                quadTo(568.04f, 451.4f, 564f, 457f)
                lineTo(480f, 585f)
                lineTo(397f, 459f)
                quadTo(392f, 452f, 385.25f, 448.5f)
                quadTo(378.5f, 445f, 371f, 445f)
                lineTo(355.86f, 445f)
                quadTo(342.32f, 445f, 333.16f, 454.2f)
                quadTo(324f, 463.4f, 324f, 477f)
                lineTo(324f, 689f)
                quadTo(324f, 701.75f, 332.68f, 710.37f)
                quadTo(341.35f, 719f, 354.18f, 719f)
                quadTo(367f, 719f, 375.5f, 710.37f)
                quadTo(384f, 701.75f, 384f, 689f)
                lineTo(384f, 535f)
                lineTo(455f, 642f)
                quadTo(460f, 649f, 466f, 652.5f)
                quadTo(472f, 656f, 480f, 656f)
                quadTo(488f, 656f, 494f, 653f)
                close()
                moveTo(738f, 820f)
                lineTo(223f, 820f)
                lineTo(738f, 820f)
                close()
            }
        }.build()
        return _Museum!!
    }

@Suppress("ObjectPropertyName")
private var _Museum: ImageVector? = null
