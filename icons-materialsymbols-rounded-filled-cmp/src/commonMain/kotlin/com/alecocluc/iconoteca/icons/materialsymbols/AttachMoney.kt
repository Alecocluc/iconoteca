package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AttachMoney: ImageVector
    get() {
        if (_AttachMoney != null) {
            return _AttachMoney!!
        }
        _AttachMoney = ImageVector.Builder(
            name = "AttachMoney",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 840f)
                quadTo(468f, 840f, 459.5f, 831.5f)
                quadTo(451f, 823f, 451f, 810f)
                lineTo(451f, 756f)
                quadTo(403f, 748f, 369f, 722f)
                quadTo(335f, 696f, 316f, 656f)
                quadTo(311f, 645f, 316f, 633f)
                quadTo(321f, 621f, 333f, 616f)
                quadTo(344f, 611f, 355.5f, 616f)
                quadTo(367f, 621f, 373f, 632f)
                quadTo(391f, 666f, 420f, 683f)
                quadTo(449f, 700f, 487f, 700f)
                quadTo(535f, 700f, 566f, 676f)
                quadTo(597f, 652f, 597f, 610f)
                quadTo(597f, 566f, 569.5f, 542f)
                quadTo(542f, 518f, 466f, 493f)
                quadTo(394f, 470f, 358.5f, 432f)
                quadTo(323f, 394f, 323f, 337f)
                quadTo(323f, 282f, 358.5f, 245f)
                quadTo(394f, 208f, 451f, 203f)
                lineTo(451f, 150f)
                quadTo(451f, 137f, 459.5f, 128.5f)
                quadTo(468f, 120f, 481f, 120f)
                quadTo(494f, 120f, 502.5f, 128.5f)
                quadTo(511f, 137f, 511f, 150f)
                lineTo(511f, 203f)
                quadTo(547f, 208f, 575.5f, 225f)
                quadTo(604f, 242f, 623f, 269f)
                quadTo(630f, 279f, 626f, 290.5f)
                quadTo(622f, 302f, 610f, 307f)
                quadTo(599f, 312f, 587f, 308f)
                quadTo(575f, 304f, 567f, 293f)
                quadTo(553f, 275f, 532.5f, 266.5f)
                quadTo(512f, 258f, 483f, 258f)
                quadTo(437f, 258f, 410f, 279f)
                quadTo(383f, 300f, 383f, 336f)
                quadTo(383f, 374f, 413f, 397.5f)
                quadTo(443f, 421f, 524f, 446f)
                quadTo(592f, 467f, 624.5f, 506.5f)
                quadTo(657f, 546f, 657f, 606f)
                quadTo(657f, 669f, 620f, 707.5f)
                quadTo(583f, 746f, 511f, 757f)
                lineTo(511f, 810f)
                quadTo(511f, 823f, 502.5f, 831.5f)
                quadTo(494f, 840f, 481f, 840f)
                close()
            }
        }.build()
        return _AttachMoney!!
    }

@Suppress("ObjectPropertyName")
private var _AttachMoney: ImageVector? = null
