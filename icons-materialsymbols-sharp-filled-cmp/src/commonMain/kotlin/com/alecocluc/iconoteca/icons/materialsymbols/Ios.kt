package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Ios: ImageVector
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
                moveTo(287f, 680f)
                lineTo(287f, 280f)
                lineTo(512f, 280f)
                lineTo(512f, 680f)
                lineTo(287f, 680f)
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
                lineTo(575f, 506f)
                lineTo(575f, 280f)
                lineTo(800f, 280f)
                lineTo(800f, 340f)
                lineTo(635f, 340f)
                lineTo(635f, 446f)
                lineTo(800f, 446f)
                lineTo(800f, 680f)
                lineTo(575f, 680f)
                close()
            }
        }.build()
        return _Ios!!
    }

@Suppress("ObjectPropertyName")
private var _Ios: ImageVector? = null
