package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AdminPanelSettings: ImageVector
    get() {
        if (_AdminPanelSettings != null) {
            return _AdminPanelSettings!!
        }
        _AdminPanelSettings = ImageVector.Builder(
            name = "AdminPanelSettings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(693f, 880f)
                quadTo(615f, 880f, 560f, 824.5f)
                quadTo(505f, 769f, 505f, 693f)
                quadTo(505f, 615f, 560f, 559.5f)
                quadTo(615f, 504f, 693f, 504f)
                quadTo(770f, 504f, 825.5f, 559.5f)
                quadTo(881f, 615f, 881f, 693f)
                quadTo(881f, 769f, 825.5f, 824.5f)
                quadTo(770f, 880f, 693f, 880f)
                close()
                moveTo(480f, 880f)
                quadTo(342f, 848f, 251f, 723.5f)
                quadTo(160f, 599f, 160f, 438f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 469f)
                quadTo(775f, 457f, 748f, 450.5f)
                quadTo(721f, 444f, 693f, 444f)
                quadTo(590f, 444f, 517.5f, 517f)
                quadTo(445f, 590f, 445f, 693f)
                quadTo(445f, 741f, 464.5f, 787f)
                quadTo(484f, 833f, 518f, 867f)
                quadTo(509f, 872f, 499f, 874.5f)
                quadTo(489f, 877f, 480f, 880f)
                close()
                moveTo(735f, 671f)
                quadTo(753f, 652f, 753f, 626f)
                quadTo(753f, 600f, 735f, 582f)
                quadTo(717f, 564f, 691f, 564f)
                quadTo(665f, 564f, 646f, 582f)
                quadTo(627f, 600f, 627f, 626f)
                quadTo(627f, 652f, 646f, 671f)
                quadTo(665f, 690f, 691f, 690f)
                quadTo(717f, 690f, 735f, 671f)
                close()
                moveTo(690f, 815f)
                quadTo(723f, 815f, 750f, 801f)
                quadTo(777f, 787f, 796f, 761f)
                quadTo(770f, 747f, 744f, 740f)
                quadTo(718f, 733f, 690f, 733f)
                quadTo(662f, 733f, 635.5f, 740f)
                quadTo(609f, 747f, 584f, 761f)
                quadTo(603f, 787f, 629.5f, 801f)
                quadTo(656f, 815f, 690f, 815f)
                close()
            }
        }.build()
        return _AdminPanelSettings!!
    }

@Suppress("ObjectPropertyName")
private var _AdminPanelSettings: ImageVector? = null
