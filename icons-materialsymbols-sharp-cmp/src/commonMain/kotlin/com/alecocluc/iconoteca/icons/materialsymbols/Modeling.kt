package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Modeling: ImageVector
    get() {
        if (_Modeling != null) {
            return _Modeling!!
        }
        _Modeling = ImageVector.Builder(
            name = "Modeling",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(718f, 815f)
                lineTo(569f, 665f)
                lineTo(718f, 515f)
                lineTo(760f, 558f)
                lineTo(684f, 635f)
                lineTo(880f, 636f)
                lineTo(880f, 696f)
                lineTo(684f, 695f)
                lineTo(760f, 772f)
                lineTo(718f, 815f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 533f)
                lineTo(469f, 533f)
                lineTo(469f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(409f, 740f)
                lineTo(409f, 593f)
                lineTo(140f, 593f)
                lineTo(140f, 740f)
                close()
                moveTo(242f, 443f)
                lineTo(200f, 401f)
                lineTo(276f, 323f)
                lineTo(80f, 323f)
                lineTo(80f, 263f)
                lineTo(276f, 263f)
                lineTo(200f, 186f)
                lineTo(242f, 144f)
                lineTo(391f, 293f)
                lineTo(242f, 443f)
                close()
                moveTo(491f, 427f)
                lineTo(491f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 427f)
                lineTo(491f, 427f)
                close()
                moveTo(551f, 367f)
                lineTo(820f, 367f)
                lineTo(820f, 220f)
                lineTo(551f, 220f)
                lineTo(551f, 367f)
                close()
                moveTo(409f, 740f)
                lineTo(409f, 593f)
                lineTo(409f, 740f)
                close()
                moveTo(551f, 367f)
                lineTo(551f, 220f)
                lineTo(551f, 367f)
                close()
            }
        }.build()
        return _Modeling!!
    }

@Suppress("ObjectPropertyName")
private var _Modeling: ImageVector? = null
