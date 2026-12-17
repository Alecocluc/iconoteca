package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FoldedHands: ImageVector
    get() {
        if (_FoldedHands != null) {
            return _FoldedHands!!
        }
        _FoldedHands = ImageVector.Builder(
            name = "FoldedHands",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(593f, 880f)
                quadTo(585f, 880f, 578f, 876.5f)
                quadTo(571f, 873f, 567f, 866f)
                lineTo(509f, 774f)
                quadTo(504f, 766f, 502f, 758f)
                quadTo(500f, 750f, 500f, 742f)
                lineTo(500f, 495f)
                quadTo(500f, 458f, 514.5f, 427f)
                quadTo(529f, 396f, 561f, 396f)
                quadTo(569f, 396f, 574.5f, 400f)
                quadTo(580f, 404f, 584f, 410f)
                lineTo(640f, 516f)
                lineTo(640f, 620f)
                quadTo(640f, 628f, 646f, 634f)
                quadTo(652f, 640f, 660f, 640f)
                quadTo(668f, 640f, 674f, 634f)
                quadTo(680f, 628f, 680f, 620f)
                lineTo(680f, 519f)
                quadTo(680f, 511f, 678.5f, 504.5f)
                quadTo(677f, 498f, 673f, 491f)
                lineTo(534f, 233f)
                quadTo(516f, 199f, 517.5f, 161.5f)
                quadTo(519f, 124f, 539f, 91f)
                quadTo(548f, 80f, 562.5f, 79f)
                quadTo(577f, 78f, 586f, 89f)
                lineTo(827f, 370f)
                quadTo(833f, 378f, 837f, 386f)
                quadTo(841f, 394f, 842f, 404f)
                lineTo(877f, 848f)
                quadTo(878f, 861f, 870f, 870.5f)
                quadTo(862f, 880f, 848f, 880f)
                lineTo(593f, 880f)
                close()
                moveTo(112f, 880f)
                quadTo(98f, 880f, 90f, 870.5f)
                quadTo(82f, 861f, 83f, 848f)
                lineTo(118f, 404f)
                quadTo(119f, 394f, 123f, 386f)
                quadTo(127f, 378f, 133f, 370f)
                lineTo(374f, 89f)
                quadTo(383f, 78f, 397f, 78.5f)
                quadTo(411f, 79f, 420f, 90f)
                quadTo(440f, 123f, 442f, 161f)
                quadTo(444f, 199f, 426f, 233f)
                lineTo(287f, 491f)
                quadTo(283f, 498f, 281.5f, 504.5f)
                quadTo(280f, 511f, 280f, 519f)
                lineTo(280f, 620f)
                quadTo(280f, 628f, 286f, 634f)
                quadTo(292f, 640f, 300f, 640f)
                quadTo(308f, 640f, 314f, 634f)
                quadTo(320f, 628f, 320f, 620f)
                lineTo(320f, 516f)
                lineTo(376f, 410f)
                quadTo(380f, 403f, 385.5f, 399f)
                quadTo(391f, 395f, 399f, 395f)
                quadTo(431f, 395f, 445.5f, 426.5f)
                quadTo(460f, 458f, 460f, 495f)
                lineTo(460f, 742f)
                quadTo(460f, 750f, 458f, 758f)
                quadTo(456f, 766f, 451f, 774f)
                lineTo(393f, 866f)
                quadTo(389f, 873f, 382f, 876.5f)
                quadTo(375f, 880f, 367f, 880f)
                lineTo(112f, 880f)
                close()
            }
        }.build()
        return _FoldedHands!!
    }

@Suppress("ObjectPropertyName")
private var _FoldedHands: ImageVector? = null
