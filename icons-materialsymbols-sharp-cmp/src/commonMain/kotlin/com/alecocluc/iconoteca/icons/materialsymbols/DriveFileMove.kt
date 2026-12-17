package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DriveFileMove: ImageVector
    get() {
        if (_DriveFileMove != null) {
            return _DriveFileMove!!
        }
        _DriveFileMove = ImageVector.Builder(
            name = "DriveFileMove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(526f, 550f)
                lineTo(451f, 625f)
                lineTo(493f, 667f)
                lineTo(640f, 520f)
                lineTo(493f, 373f)
                lineTo(451f, 415f)
                lineTo(526f, 490f)
                lineTo(320f, 490f)
                lineTo(320f, 550f)
                lineTo(526f, 550f)
                close()
            }
        }.build()
        return _DriveFileMove!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileMove: ImageVector? = null
