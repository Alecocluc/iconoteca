package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowRightAlt: ImageVector
    get() {
        if (_ArrowRightAlt != null) {
            return _ArrowRightAlt!!
        }
        _ArrowRightAlt = ImageVector.Builder(
            name = "ArrowRightAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 718f)
                lineTo(517f, 676f)
                lineTo(685f, 508f)
                lineTo(160f, 508f)
                lineTo(160f, 448f)
                lineTo(685f, 448f)
                lineTo(516f, 279f)
                lineTo(559f, 237f)
                lineTo(800f, 478f)
                lineTo(560f, 718f)
                close()
            }
        }.build()
        return _ArrowRightAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightAlt: ImageVector? = null
