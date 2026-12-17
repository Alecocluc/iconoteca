package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Storm: ImageVector
    get() {
        if (_Storm != null) {
            return _Storm!!
        }
        _Storm = ImageVector.Builder(
            name = "Storm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(747f, 880f)
                quadTo(773f, 811f, 781.5f, 739f)
                quadTo(790f, 667f, 782f, 594f)
                quadTo(749f, 689f, 666.5f, 745.5f)
                quadTo(584f, 802f, 483f, 802f)
                quadTo(398f, 802f, 329f, 761.5f)
                quadTo(260f, 721f, 212f, 654f)
                quadTo(164f, 587f, 138f, 499.5f)
                quadTo(112f, 412f, 112f, 319f)
                quadTo(112f, 258f, 120.5f, 197.5f)
                quadTo(129f, 137f, 151f, 80f)
                lineTo(213f, 80f)
                quadTo(188f, 149f, 180f, 221f)
                quadTo(172f, 293f, 178f, 365f)
                quadTo(212f, 269f, 296f, 213.5f)
                quadTo(380f, 158f, 483f, 158f)
                quadTo(568f, 158f, 635.5f, 198.5f)
                quadTo(703f, 239f, 750.5f, 306.5f)
                quadTo(798f, 374f, 823f, 460.5f)
                quadTo(848f, 547f, 848f, 640f)
                quadTo(848f, 702f, 839.5f, 762.5f)
                quadTo(831f, 823f, 809f, 880f)
                lineTo(747f, 880f)
                close()
                moveTo(483f, 740f)
                quadTo(592f, 740f, 667.5f, 664.5f)
                quadTo(743f, 589f, 743f, 480f)
                quadTo(743f, 371f, 667.5f, 295.5f)
                quadTo(592f, 220f, 483f, 220f)
                quadTo(374f, 220f, 298.5f, 295.5f)
                quadTo(223f, 371f, 223f, 480f)
                quadTo(223f, 589f, 298.5f, 664.5f)
                quadTo(374f, 740f, 483f, 740f)
                close()
                moveTo(589.5f, 586.5f)
                quadTo(633f, 543f, 633f, 480f)
                quadTo(633f, 417f, 589.5f, 373.5f)
                quadTo(546f, 330f, 483f, 330f)
                quadTo(420f, 330f, 376.5f, 373.5f)
                quadTo(333f, 417f, 333f, 480f)
                quadTo(333f, 543f, 376.5f, 586.5f)
                quadTo(420f, 630f, 483f, 630f)
                quadTo(546f, 630f, 589.5f, 586.5f)
                close()
                moveTo(419f, 544f)
                quadTo(393f, 518f, 393f, 480f)
                quadTo(393f, 442f, 419f, 416f)
                quadTo(445f, 390f, 483f, 390f)
                quadTo(521f, 390f, 547f, 416f)
                quadTo(573f, 442f, 573f, 480f)
                quadTo(573f, 518f, 547f, 544f)
                quadTo(521f, 570f, 483f, 570f)
                quadTo(445f, 570f, 419f, 544f)
                close()
                moveTo(483f, 480f)
                close()
            }
        }.build()
        return _Storm!!
    }

@Suppress("ObjectPropertyName")
private var _Storm: ImageVector? = null
