package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HandPackage: ImageVector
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
                moveTo(620f, 139f)
                lineTo(340f, 139f)
                lineTo(340f, 451f)
                lineTo(620f, 451f)
                lineTo(620f, 139f)
                close()
                moveTo(820f, 139f)
                lineTo(680f, 139f)
                lineTo(680f, 451f)
                lineTo(820f, 451f)
                lineTo(820f, 139f)
                close()
                moveTo(571f, 511f)
                lineTo(310f, 511f)
                lineTo(310f, 781f)
                lineTo(586f, 781f)
                lineTo(795f, 596f)
                quadTo(781f, 584f, 766f, 577f)
                quadTo(751f, 570f, 734f, 568f)
                quadTo(717f, 566f, 701.5f, 570.5f)
                quadTo(686f, 575f, 672f, 586f)
                lineTo(566f, 671f)
                lineTo(420f, 671f)
                lineTo(420f, 611f)
                lineTo(546f, 611f)
                lineTo(592f, 573f)
                quadTo(602f, 565f, 604.5f, 555f)
                quadTo(607f, 545f, 604f, 535f)
                quadTo(601f, 525f, 592.5f, 518f)
                quadTo(584f, 511f, 571f, 511f)
                close()
                moveTo(250f, 511f)
                lineTo(140f, 511f)
                lineTo(140f, 821f)
                lineTo(250f, 821f)
                lineTo(250f, 511f)
                close()
                moveTo(280f, 511f)
                lineTo(280f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 511f)
                lineTo(280f, 511f)
                close()
                moveTo(306f, 881f)
                lineTo(80f, 881f)
                lineTo(80f, 451f)
                lineTo(571f, 451f)
                quadTo(652f, 451f, 725f, 480f)
                quadTo(798f, 509f, 851f, 569f)
                lineTo(880f, 601f)
                lineTo(609f, 841f)
                lineTo(306f, 841f)
                lineTo(306f, 881f)
                close()
            }
        }.build()
        return _HandPackage!!
    }

@Suppress("ObjectPropertyName")
private var _HandPackage: ImageVector? = null
