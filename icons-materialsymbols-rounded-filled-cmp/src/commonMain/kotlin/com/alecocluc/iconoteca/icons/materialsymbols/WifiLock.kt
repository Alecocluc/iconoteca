package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WifiLock: ImageVector
    get() {
        if (_WifiLock != null) {
            return _WifiLock!!
        }
        _WifiLock = ImageVector.Builder(
            name = "WifiLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458f, 811f)
                quadTo(447f, 807f, 438f, 798f)
                lineTo(48f, 408f)
                quadTo(39f, 399f, 34f, 387f)
                quadTo(29f, 375f, 29f, 363f)
                quadTo(29f, 349f, 34.5f, 336.5f)
                quadTo(40f, 324f, 51f, 315f)
                quadTo(143f, 241f, 251.5f, 200.5f)
                quadTo(360f, 160f, 480f, 160f)
                quadTo(600f, 160f, 708.5f, 200.5f)
                quadTo(817f, 241f, 909f, 315f)
                quadTo(920f, 324f, 925.5f, 336f)
                quadTo(931f, 348f, 931f, 362f)
                quadTo(931f, 374f, 926.5f, 386f)
                quadTo(922f, 398f, 912f, 408f)
                lineTo(838f, 482f)
                quadTo(833f, 487f, 826.5f, 488.5f)
                quadTo(820f, 490f, 813f, 488f)
                quadTo(799f, 484f, 784.5f, 483f)
                quadTo(770f, 482f, 756f, 482f)
                quadTo(671f, 484f, 611f, 544f)
                quadTo(551f, 604f, 549f, 689f)
                quadTo(549f, 703f, 550f, 717.5f)
                quadTo(551f, 732f, 555f, 746f)
                quadTo(557f, 753f, 555.5f, 759.5f)
                quadTo(554f, 766f, 549f, 771f)
                lineTo(522f, 798f)
                quadTo(513f, 807f, 502f, 811f)
                quadTo(491f, 815f, 480f, 815f)
                quadTo(469f, 815f, 458f, 811f)
                close()
                moveTo(682f, 840f)
                quadTo(665f, 840f, 653.5f, 828.5f)
                quadTo(642f, 817f, 642f, 800f)
                lineTo(642f, 682f)
                quadTo(642f, 665f, 653.5f, 653.5f)
                quadTo(665f, 642f, 682f, 642f)
                lineTo(683f, 642f)
                lineTo(683f, 603f)
                quadTo(683f, 569f, 707f, 545f)
                quadTo(731f, 521f, 765f, 521f)
                quadTo(799f, 521f, 823f, 545f)
                quadTo(847f, 569f, 847f, 603f)
                lineTo(847f, 642f)
                lineTo(848f, 642f)
                quadTo(865f, 642f, 876.5f, 653.5f)
                quadTo(888f, 665f, 888f, 682f)
                lineTo(888f, 800f)
                quadTo(888f, 817f, 876.5f, 828.5f)
                quadTo(865f, 840f, 848f, 840f)
                lineTo(682f, 840f)
                close()
                moveTo(723f, 642f)
                lineTo(807f, 642f)
                lineTo(807f, 603f)
                quadTo(807f, 584f, 795.5f, 572.5f)
                quadTo(784f, 561f, 765f, 561f)
                quadTo(746f, 561f, 734.5f, 572.5f)
                quadTo(723f, 584f, 723f, 603f)
                lineTo(723f, 642f)
                close()
            }
        }.build()
        return _WifiLock!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLock: ImageVector? = null
