package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Atm: ImageVector
    get() {
        if (_Atm != null) {
            return _Atm!!
        }
        _Atm = ImageVector.Builder(
            name = "Atm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409f, 600f)
                lineTo(409f, 408f)
                lineTo(329f, 408f)
                lineTo(329f, 360f)
                lineTo(537f, 360f)
                lineTo(537f, 408f)
                lineTo(457f, 408f)
                lineTo(457f, 600f)
                lineTo(409f, 600f)
                close()
                moveTo(80f, 600f)
                lineTo(80f, 394f)
                quadTo(80f, 379f, 89.5f, 369.5f)
                quadTo(99f, 360f, 114f, 360f)
                lineTo(253f, 360f)
                quadTo(268f, 360f, 277.5f, 369.5f)
                quadTo(287f, 379f, 287f, 394f)
                lineTo(287f, 600f)
                lineTo(239f, 600f)
                lineTo(239f, 523f)
                lineTo(128f, 523f)
                lineTo(128f, 600f)
                lineTo(80f, 600f)
                close()
                moveTo(128f, 475f)
                lineTo(239f, 475f)
                lineTo(239f, 408f)
                lineTo(128f, 408f)
                lineTo(128f, 475f)
                close()
                moveTo(586f, 600f)
                lineTo(586f, 394f)
                quadTo(586f, 379f, 595.5f, 369.5f)
                quadTo(605f, 360f, 620f, 360f)
                lineTo(846f, 360f)
                quadTo(861f, 360f, 870.5f, 369.5f)
                quadTo(880f, 379f, 880f, 394f)
                lineTo(880f, 600f)
                lineTo(832f, 600f)
                lineTo(832f, 408f)
                lineTo(757f, 408f)
                lineTo(757f, 558f)
                lineTo(709f, 558f)
                lineTo(709f, 408f)
                lineTo(634f, 408f)
                lineTo(634f, 600f)
                lineTo(586f, 600f)
                close()
            }
        }.build()
        return _Atm!!
    }

@Suppress("ObjectPropertyName")
private var _Atm: ImageVector? = null
