package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Join: ImageVector
    get() {
        if (_Join != null) {
            return _Join!!
        }
        _Join = ImageVector.Builder(
            name = "Join",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 760f)
                quadTo(606f, 760f, 575.5f, 752.5f)
                quadTo(545f, 745f, 516f, 731f)
                quadTo(573f, 681f, 606.5f, 616.5f)
                quadTo(640f, 552f, 640f, 480f)
                quadTo(640f, 408f, 606.5f, 343.5f)
                quadTo(573f, 279f, 516f, 229f)
                quadTo(545f, 215f, 575.5f, 207.5f)
                quadTo(606f, 200f, 640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                close()
                moveTo(480f, 710f)
                quadTo(426f, 672f, 393f, 612f)
                quadTo(360f, 552f, 360f, 480f)
                quadTo(360f, 408f, 393f, 348f)
                quadTo(426f, 288f, 480f, 250f)
                quadTo(535f, 288f, 567.5f, 348f)
                quadTo(600f, 408f, 600f, 480f)
                quadTo(600f, 552f, 567.5f, 612f)
                quadTo(535f, 672f, 480f, 710f)
                close()
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                quadTo(354f, 200f, 385f, 207.5f)
                quadTo(416f, 215f, 444f, 229f)
                quadTo(387f, 279f, 353.5f, 343.5f)
                quadTo(320f, 408f, 320f, 480f)
                quadTo(320f, 557f, 353f, 622f)
                quadTo(386f, 687f, 443f, 732f)
                quadTo(415f, 746f, 384f, 753f)
                quadTo(353f, 760f, 320f, 760f)
                close()
            }
        }.build()
        return _Join!!
    }

@Suppress("ObjectPropertyName")
private var _Join: ImageVector? = null
