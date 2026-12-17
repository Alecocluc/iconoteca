package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Ios: ImageVector
    get() {
        if (_Ios != null) {
            return _Ios!!
        }
        _Ios = ImageVector.Builder(
            name = "Ios",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 345f)
                lineTo(160f, 285f)
                lineTo(220f, 285f)
                lineTo(220f, 345f)
                lineTo(160f, 345f)
                close()
                moveTo(160f, 680f)
                lineTo(160f, 405f)
                lineTo(220f, 405f)
                lineTo(220f, 680f)
                lineTo(160f, 680f)
                close()
                moveTo(452f, 680f)
                lineTo(347f, 680f)
                quadTo(322.25f, 680f, 304.63f, 662.37f)
                quadTo(287f, 644.75f, 287f, 620f)
                lineTo(287f, 340f)
                quadTo(287f, 315.25f, 304.63f, 297.62f)
                quadTo(322.25f, 280f, 347f, 280f)
                lineTo(452f, 280f)
                quadTo(476.75f, 280f, 494.38f, 297.62f)
                quadTo(512f, 315.25f, 512f, 340f)
                lineTo(512f, 620f)
                quadTo(512f, 644.75f, 494.38f, 662.37f)
                quadTo(476.75f, 680f, 452f, 680f)
                close()
                moveTo(347f, 620f)
                lineTo(452f, 620f)
                lineTo(452f, 340f)
                lineTo(347f, 340f)
                lineTo(347f, 620f)
                close()
                moveTo(575f, 680f)
                lineTo(575f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 506f)
                lineTo(635f, 506f)
                quadTo(610.25f, 506f, 592.63f, 488.37f)
                quadTo(575f, 470.75f, 575f, 446f)
                lineTo(575f, 340f)
                quadTo(575f, 315.25f, 592.63f, 297.62f)
                quadTo(610.25f, 280f, 635f, 280f)
                lineTo(800f, 280f)
                lineTo(800f, 340f)
                lineTo(635f, 340f)
                lineTo(635f, 446f)
                lineTo(740f, 446f)
                quadTo(764.75f, 446f, 782.38f, 463.62f)
                quadTo(800f, 481.25f, 800f, 506f)
                lineTo(800f, 620f)
                quadTo(800f, 644.75f, 782.38f, 662.37f)
                quadTo(764.75f, 680f, 740f, 680f)
                lineTo(575f, 680f)
                close()
            }
        }.build()
        return _Ios!!
    }

@Suppress("ObjectPropertyName")
private var _Ios: ImageVector? = null
