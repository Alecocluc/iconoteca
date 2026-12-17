package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhotoCameraBack: ImageVector
    get() {
        if (_PhotoCameraBack != null) {
            return _PhotoCameraBack!!
        }
        _PhotoCameraBack = ImageVector.Builder(
            name = "PhotoCameraBack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(880f, 207f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
                moveTo(253f, 700f)
                lineTo(713f, 700f)
                lineTo(571f, 513f)
                lineTo(445f, 680f)
                lineTo(353f, 566f)
                lineTo(253f, 700f)
                close()
            }
        }.build()
        return _PhotoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraBack: ImageVector? = null
