package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VideoSettings: ImageVector
    get() {
        if (_VideoSettings != null) {
            return _VideoSettings!!
        }
        _VideoSettings = ImageVector.Builder(
            name = "VideoSettings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(513f, 820f)
                lineTo(140f, 820f)
                quadTo(116f, 820f, 98f, 802f)
                quadTo(80f, 784f, 80f, 760f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(834f, 160f)
                quadTo(858f, 160f, 876f, 178f)
                quadTo(894f, 196f, 894f, 220f)
                lineTo(894f, 466f)
                lineTo(834f, 466f)
                lineTo(834f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 760f)
                lineTo(513f, 760f)
                lineTo(513f, 820f)
                close()
                moveTo(395f, 663f)
                lineTo(395f, 317f)
                lineTo(658f, 490f)
                lineTo(395f, 663f)
                close()
                moveTo(730f, 920f)
                lineTo(725f, 872f)
                quadTo(705f, 866f, 684f, 854.5f)
                quadTo(663f, 843f, 650f, 829f)
                lineTo(608f, 849f)
                lineTo(573f, 795f)
                lineTo(611f, 765f)
                quadTo(606f, 742f, 606f, 723.5f)
                quadTo(606f, 705f, 611f, 682f)
                lineTo(573f, 652f)
                lineTo(608f, 597f)
                lineTo(650f, 617f)
                quadTo(663f, 605f, 684f, 593f)
                quadTo(705f, 581f, 725f, 575f)
                lineTo(730f, 526f)
                lineTo(790f, 526f)
                lineTo(796f, 575f)
                quadTo(816f, 581f, 837f, 593f)
                quadTo(858f, 605f, 871f, 617f)
                lineTo(913f, 597f)
                lineTo(948f, 652f)
                lineTo(910f, 682f)
                quadTo(915f, 705f, 915f, 723.5f)
                quadTo(915f, 742f, 910f, 765f)
                lineTo(948f, 795f)
                lineTo(913f, 849f)
                lineTo(871f, 829f)
                quadTo(858f, 843f, 837f, 854.5f)
                quadTo(816f, 866f, 796f, 872f)
                lineTo(790f, 920f)
                lineTo(730f, 920f)
                close()
                moveTo(760f, 825f)
                quadTo(804f, 825f, 833f, 796f)
                quadTo(862f, 767f, 862f, 723f)
                quadTo(862f, 679f, 833f, 650f)
                quadTo(804f, 621f, 760f, 621f)
                quadTo(716f, 621f, 687f, 650f)
                quadTo(658f, 679f, 658f, 723f)
                quadTo(658f, 767f, 687f, 796f)
                quadTo(716f, 825f, 760f, 825f)
                close()
            }
        }.build()
        return _VideoSettings!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings: ImageVector? = null
