package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SwipeRightAlt: ImageVector
    get() {
        if (_SwipeRightAlt != null) {
            return _SwipeRightAlt!!
        }
        _SwipeRightAlt = ImageVector.Builder(
            name = "SwipeRightAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 680f)
                quadTo(277f, 680f, 218.5f, 621.5f)
                quadTo(160f, 563f, 160f, 480f)
                quadTo(160f, 397f, 218.5f, 338.5f)
                quadTo(277f, 280f, 360f, 280f)
                quadTo(442f, 280f, 493.5f, 330.5f)
                quadTo(545f, 381f, 559f, 450f)
                lineTo(766f, 450f)
                lineTo(698f, 382f)
                quadTo(689f, 373f, 689f, 361f)
                quadTo(689f, 349f, 698f, 340f)
                quadTo(707f, 331f, 719f, 331f)
                quadTo(731f, 331f, 740f, 340f)
                lineTo(859f, 459f)
                quadTo(864f, 464f, 866f, 469f)
                quadTo(868f, 474f, 868f, 480f)
                quadTo(868f, 486f, 866f, 491f)
                quadTo(864f, 496f, 859f, 501f)
                lineTo(740f, 620f)
                quadTo(731f, 629f, 719f, 629f)
                quadTo(707f, 629f, 698f, 620f)
                quadTo(689f, 611f, 689f, 599f)
                quadTo(689f, 587f, 698f, 578f)
                lineTo(766f, 510f)
                lineTo(559f, 510f)
                quadTo(545f, 579f, 493.5f, 629.5f)
                quadTo(442f, 680f, 360f, 680f)
                close()
                moveTo(459f, 579f)
                quadTo(500f, 538f, 500f, 480f)
                quadTo(500f, 422f, 459f, 381f)
                quadTo(418f, 340f, 360f, 340f)
                quadTo(302f, 340f, 261f, 381f)
                quadTo(220f, 422f, 220f, 480f)
                quadTo(220f, 538f, 261f, 579f)
                quadTo(302f, 620f, 360f, 620f)
                quadTo(418f, 620f, 459f, 579f)
                close()
                moveTo(360f, 480f)
                close()
            }
        }.build()
        return _SwipeRightAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRightAlt: ImageVector? = null
