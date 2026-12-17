package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InsertPageBreak: ImageVector
    get() {
        if (_InsertPageBreak != null) {
            return _InsertPageBreak!!
        }
        _InsertPageBreak = ImageVector.Builder(
            name = "InsertPageBreak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 650f)
                lineTo(220f, 650f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 650f)
                lineTo(800f, 650f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(160f, 470f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 470f)
                lineTo(740f, 470f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 470f)
                lineTo(160f, 470f)
                close()
                moveTo(350f, 590f)
                lineTo(350f, 530f)
                lineTo(610f, 530f)
                lineTo(610f, 590f)
                lineTo(350f, 590f)
                close()
                moveTo(670f, 590f)
                lineTo(670f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 590f)
                lineTo(670f, 590f)
                close()
                moveTo(40f, 590f)
                lineTo(40f, 530f)
                lineTo(290f, 530f)
                lineTo(290f, 590f)
                lineTo(40f, 590f)
                close()
                moveTo(480f, 470f)
                close()
                moveTo(480f, 650f)
                close()
            }
        }.build()
        return _InsertPageBreak!!
    }

@Suppress("ObjectPropertyName")
private var _InsertPageBreak: ImageVector? = null
