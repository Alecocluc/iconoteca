package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CandlestickChart: ImageVector
    get() {
        if (_CandlestickChart != null) {
            return _CandlestickChart!!
        }
        _CandlestickChart = ImageVector.Builder(
            name = "CandlestickChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 800f)
                lineTo(280f, 710f)
                lineTo(200f, 710f)
                lineTo(200f, 250f)
                lineTo(280f, 250f)
                lineTo(280f, 160f)
                lineTo(340f, 160f)
                lineTo(340f, 250f)
                lineTo(420f, 250f)
                lineTo(420f, 710f)
                lineTo(340f, 710f)
                lineTo(340f, 800f)
                lineTo(280f, 800f)
                close()
                moveTo(260f, 650f)
                lineTo(360f, 650f)
                lineTo(360f, 310f)
                lineTo(260f, 310f)
                lineTo(260f, 650f)
                close()
                moveTo(620f, 800f)
                lineTo(620f, 590f)
                lineTo(540f, 590f)
                lineTo(540f, 330f)
                lineTo(620f, 330f)
                lineTo(620f, 160f)
                lineTo(680f, 160f)
                lineTo(680f, 330f)
                lineTo(760f, 330f)
                lineTo(760f, 590f)
                lineTo(680f, 590f)
                lineTo(680f, 800f)
                lineTo(620f, 800f)
                close()
                moveTo(600f, 530f)
                lineTo(700f, 530f)
                lineTo(700f, 390f)
                lineTo(600f, 390f)
                lineTo(600f, 530f)
                close()
                moveTo(310f, 480f)
                close()
                moveTo(650f, 460f)
                close()
            }
        }.build()
        return _CandlestickChart!!
    }

@Suppress("ObjectPropertyName")
private var _CandlestickChart: ImageVector? = null
