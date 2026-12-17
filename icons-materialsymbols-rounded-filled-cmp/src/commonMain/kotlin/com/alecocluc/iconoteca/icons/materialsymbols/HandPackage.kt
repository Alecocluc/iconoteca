package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HandPackage: ImageVector
    get() {
        if (_HandPackage != null) {
            return _HandPackage!!
        }
        _HandPackage = ImageVector.Builder(
            name = "HandPackage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 451f)
                quadTo(314f, 451f, 297f, 434f)
                quadTo(280f, 417f, 280f, 391f)
                lineTo(280f, 139f)
                quadTo(280f, 114f, 297f, 96.5f)
                quadTo(314f, 79f, 340f, 79f)
                lineTo(620f, 79f)
                lineTo(620f, 451f)
                lineTo(340f, 451f)
                close()
                moveTo(680f, 451f)
                lineTo(680f, 79f)
                lineTo(820f, 79f)
                quadTo(845f, 79f, 862.5f, 96.5f)
                quadTo(880f, 114f, 880f, 139f)
                lineTo(880f, 391f)
                quadTo(880f, 417f, 862.5f, 434f)
                quadTo(845f, 451f, 820f, 451f)
                lineTo(680f, 451f)
                close()
                moveTo(310f, 840f)
                lineTo(310f, 511f)
                lineTo(628f, 511f)
                quadTo(643f, 511f, 653f, 519.5f)
                quadTo(663f, 528f, 667f, 539f)
                quadTo(672f, 550f, 668.5f, 563f)
                quadTo(665f, 576f, 654f, 585f)
                lineTo(597f, 632f)
                lineTo(460f, 632f)
                quadTo(447f, 632f, 438.5f, 640.5f)
                quadTo(430f, 649f, 430f, 662f)
                quadTo(430f, 675f, 438.5f, 683.5f)
                quadTo(447f, 692f, 460f, 692f)
                lineTo(599f, 692f)
                quadTo(610f, 692f, 619.5f, 688.5f)
                quadTo(629f, 685f, 637f, 678f)
                lineTo(727f, 603f)
                quadTo(745f, 589f, 766.5f, 582.5f)
                quadTo(788f, 576f, 809f, 578f)
                quadTo(831f, 580f, 851.5f, 589.5f)
                quadTo(872f, 599f, 889f, 616f)
                lineTo(676f, 804f)
                quadTo(655f, 823f, 629f, 831.5f)
                quadTo(603f, 840f, 575f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(110f, 881f)
                quadTo(97f, 881f, 88.5f, 872.5f)
                quadTo(80f, 864f, 80f, 851f)
                lineTo(80f, 541f)
                quadTo(80f, 529f, 88.5f, 520f)
                quadTo(97f, 511f, 110f, 511f)
                lineTo(250f, 511f)
                lineTo(250f, 851f)
                quadTo(250f, 864f, 241f, 872.5f)
                quadTo(232f, 881f, 220f, 881f)
                lineTo(110f, 881f)
                close()
            }
        }.build()
        return _HandPackage!!
    }

@Suppress("ObjectPropertyName")
private var _HandPackage: ImageVector? = null
