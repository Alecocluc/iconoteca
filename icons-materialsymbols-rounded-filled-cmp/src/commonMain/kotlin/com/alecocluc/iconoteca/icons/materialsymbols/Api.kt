package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Api: ImageVector
    get() {
        if (_Api != null) {
            return _Api!!
        }
        _Api = ImageVector.Builder(
            name = "Api",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 585f)
                lineTo(375f, 480f)
                lineTo(480f, 375f)
                lineTo(585f, 480f)
                lineTo(480f, 585f)
                close()
                moveTo(395f, 291f)
                lineTo(312f, 208f)
                lineTo(438f, 82f)
                quadTo(447f, 73f, 458f, 69f)
                quadTo(469f, 65f, 480f, 65f)
                quadTo(491f, 65f, 502f, 69f)
                quadTo(513f, 73f, 522f, 82f)
                lineTo(648f, 208f)
                lineTo(565f, 291f)
                lineTo(480f, 206f)
                lineTo(395f, 291f)
                close()
                moveTo(208f, 648f)
                lineTo(82f, 522f)
                quadTo(73f, 513f, 69f, 502f)
                quadTo(65f, 491f, 65f, 480f)
                quadTo(65f, 469f, 69f, 458f)
                quadTo(73f, 447f, 82f, 438f)
                lineTo(208f, 312f)
                lineTo(291f, 395f)
                lineTo(206f, 480f)
                lineTo(291f, 565f)
                lineTo(208f, 648f)
                close()
                moveTo(752f, 648f)
                lineTo(669f, 565f)
                lineTo(754f, 480f)
                lineTo(669f, 395f)
                lineTo(752f, 312f)
                lineTo(878f, 438f)
                quadTo(887f, 447f, 891f, 458f)
                quadTo(895f, 469f, 895f, 480f)
                quadTo(895f, 491f, 891f, 502f)
                quadTo(887f, 513f, 878f, 522f)
                lineTo(752f, 648f)
                close()
                moveTo(438f, 878f)
                lineTo(312f, 752f)
                lineTo(395f, 669f)
                lineTo(480f, 754f)
                lineTo(565f, 669f)
                lineTo(648f, 752f)
                lineTo(522f, 878f)
                quadTo(513f, 887f, 502f, 891f)
                quadTo(491f, 895f, 480f, 895f)
                quadTo(469f, 895f, 458f, 891f)
                quadTo(447f, 887f, 438f, 878f)
                close()
            }
        }.build()
        return _Api!!
    }

@Suppress("ObjectPropertyName")
private var _Api: ImageVector? = null
