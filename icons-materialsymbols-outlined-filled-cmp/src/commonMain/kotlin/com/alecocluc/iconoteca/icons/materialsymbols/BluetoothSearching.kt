package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BluetoothSearching: ImageVector
    get() {
        if (_BluetoothSearching != null) {
            return _BluetoothSearching!!
        }
        _BluetoothSearching = ImageVector.Builder(
            name = "BluetoothSearching",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(362f, 866f)
                lineTo(362f, 552f)
                lineTo(168f, 746f)
                lineTo(126f, 704f)
                lineTo(350f, 480f)
                lineTo(126f, 256f)
                lineTo(168f, 214f)
                lineTo(362f, 408f)
                lineTo(362f, 94f)
                lineTo(392f, 94f)
                lineTo(606f, 308f)
                lineTo(434f, 480f)
                lineTo(606f, 652f)
                lineTo(392f, 866f)
                lineTo(362f, 866f)
                close()
                moveTo(422f, 408f)
                lineTo(522f, 308f)
                lineTo(422f, 210f)
                lineTo(422f, 408f)
                close()
                moveTo(422f, 750f)
                lineTo(522f, 652f)
                lineTo(422f, 552f)
                lineTo(422f, 750f)
                close()
                moveTo(659f, 567f)
                lineTo(574f, 480f)
                lineTo(659f, 395f)
                quadTo(667f, 415f, 671.5f, 436.5f)
                quadTo(676f, 458f, 676f, 480f)
                quadTo(676f, 503f, 671.5f, 524.5f)
                quadTo(667f, 546f, 659f, 567f)
                close()
                moveTo(777f, 682f)
                lineTo(733f, 639f)
                quadTo(753f, 602f, 763.5f, 562f)
                quadTo(774f, 522f, 774f, 480f)
                quadTo(774f, 438f, 763.5f, 398f)
                quadTo(753f, 358f, 733f, 321f)
                lineTo(777f, 276f)
                quadTo(806f, 322f, 820f, 374f)
                quadTo(834f, 426f, 834f, 480f)
                quadTo(834f, 534f, 820f, 585f)
                quadTo(806f, 636f, 777f, 682f)
                close()
            }
        }.build()
        return _BluetoothSearching!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSearching: ImageVector? = null
