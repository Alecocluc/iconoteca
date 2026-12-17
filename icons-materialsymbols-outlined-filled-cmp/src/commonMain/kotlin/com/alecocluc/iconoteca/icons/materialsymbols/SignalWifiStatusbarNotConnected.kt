package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalWifiStatusbarNotConnected: ImageVector
    get() {
        if (_SignalWifiStatusbarNotConnected != null) {
            return _SignalWifiStatusbarNotConnected!!
        }
        _SignalWifiStatusbarNotConnected = ImageVector.Builder(
            name = "SignalWifiStatusbarNotConnected",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(-1f, 360f)
                quadTo(98f, 264f, 220.5f, 212f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 738.5f, 212f)
                quadTo(860f, 264f, 960f, 360f)
                lineTo(925f, 395f)
                quadTo(900f, 369f, 867f, 355.5f)
                quadTo(834f, 342f, 795f, 342f)
                quadTo(717f, 342f, 662f, 397f)
                quadTo(607f, 452f, 607f, 530f)
                quadTo(607f, 569f, 621f, 600.5f)
                quadTo(635f, 632f, 662f, 658f)
                lineTo(480f, 840f)
                close()
                moveTo(769.5f, 799.5f)
                quadTo(759f, 789f, 759f, 774f)
                quadTo(759f, 759f, 769.5f, 748.5f)
                quadTo(780f, 738f, 795f, 738f)
                quadTo(810f, 738f, 820.5f, 748.5f)
                quadTo(831f, 759f, 831f, 774f)
                quadTo(831f, 789f, 820.5f, 799.5f)
                quadTo(810f, 810f, 795f, 810f)
                quadTo(780f, 810f, 769.5f, 799.5f)
                close()
                moveTo(772f, 696f)
                quadTo(772f, 654f, 780f, 629f)
                quadTo(788f, 604f, 819f, 581f)
                quadTo(845f, 562f, 854f, 547.5f)
                quadTo(863f, 533f, 863f, 514f)
                quadTo(863f, 488f, 845.5f, 471.5f)
                quadTo(828f, 455f, 800f, 455f)
                quadTo(771f, 455f, 752f, 469.5f)
                quadTo(733f, 484f, 721f, 509f)
                lineTo(680f, 484f)
                quadTo(696f, 446f, 727f, 424f)
                quadTo(758f, 402f, 800f, 402f)
                quadTo(848f, 402f, 880.5f, 433f)
                quadTo(913f, 464f, 913f, 511f)
                quadTo(913f, 542f, 900.5f, 564f)
                quadTo(888f, 586f, 862f, 607f)
                quadTo(833f, 630f, 825.5f, 646.5f)
                quadTo(818f, 663f, 818f, 696f)
                lineTo(772f, 696f)
                close()
            }
        }.build()
        return _SignalWifiStatusbarNotConnected!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiStatusbarNotConnected: ImageVector? = null
