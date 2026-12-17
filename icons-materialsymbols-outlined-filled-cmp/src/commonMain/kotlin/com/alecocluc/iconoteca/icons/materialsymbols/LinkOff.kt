package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LinkOff: ImageVector
    get() {
        if (_LinkOff != null) {
            return _LinkOff!!
        }
        _LinkOff = ImageVector.Builder(
            name = "LinkOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(750f, 669f)
                lineTo(701f, 620f)
                quadTo(752f, 610f, 786f, 572f)
                quadTo(820f, 534f, 820f, 483f)
                quadTo(820f, 425f, 779f, 384f)
                quadTo(738f, 343f, 680f, 343f)
                lineTo(525f, 343f)
                lineTo(525f, 283f)
                lineTo(680f, 283f)
                quadTo(763f, 283f, 821.5f, 341.5f)
                quadTo(880f, 400f, 880f, 483f)
                quadTo(880f, 545f, 844f, 595f)
                quadTo(808f, 645f, 750f, 669f)
                close()
                moveTo(594f, 513f)
                lineTo(534f, 453f)
                lineTo(635f, 453f)
                lineTo(635f, 513f)
                lineTo(594f, 513f)
                close()
                moveTo(814f, 904f)
                lineTo(63f, 153f)
                lineTo(106f, 110f)
                lineTo(857f, 861f)
                lineTo(814f, 904f)
                close()
                moveTo(450f, 680f)
                lineTo(280f, 680f)
                quadTo(197f, 680f, 138.5f, 621.5f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 408f, 124.5f, 353f)
                quadTo(169f, 298f, 238f, 284f)
                lineTo(294f, 340f)
                lineTo(280f, 340f)
                quadTo(222f, 340f, 181f, 381f)
                quadTo(140f, 422f, 140f, 480f)
                quadTo(140f, 538f, 181f, 579f)
                quadTo(222f, 620f, 280f, 620f)
                lineTo(450f, 620f)
                lineTo(450f, 680f)
                close()
                moveTo(325f, 510f)
                lineTo(325f, 450f)
                lineTo(404f, 450f)
                lineTo(464f, 510f)
                lineTo(325f, 510f)
                close()
            }
        }.build()
        return _LinkOff!!
    }

@Suppress("ObjectPropertyName")
private var _LinkOff: ImageVector? = null
