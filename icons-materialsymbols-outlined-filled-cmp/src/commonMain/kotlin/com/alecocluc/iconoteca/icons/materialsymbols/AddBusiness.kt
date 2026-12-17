package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddBusiness: ImageVector
    get() {
        if (_AddBusiness != null) {
            return _AddBusiness!!
        }
        _AddBusiness = ImageVector.Builder(
            name = "AddBusiness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(721f, 914f)
                lineTo(721f, 793f)
                lineTo(601f, 793f)
                lineTo(601f, 733f)
                lineTo(721f, 733f)
                lineTo(721f, 613f)
                lineTo(781f, 613f)
                lineTo(781f, 733f)
                lineTo(901f, 733f)
                lineTo(901f, 793f)
                lineTo(781f, 793f)
                lineTo(781f, 914f)
                lineTo(721f, 914f)
                close()
                moveTo(110f, 793f)
                lineTo(110f, 548f)
                lineTo(60f, 548f)
                lineTo(60f, 488f)
                lineTo(104f, 286f)
                lineTo(694f, 286f)
                lineTo(740f, 493f)
                lineTo(740f, 548f)
                lineTo(691f, 548f)
                lineTo(691f, 703f)
                lineTo(631f, 703f)
                lineTo(631f, 548f)
                lineTo(426f, 548f)
                lineTo(426f, 793f)
                lineTo(110f, 793f)
                close()
                moveTo(170f, 733f)
                lineTo(366f, 733f)
                lineTo(366f, 548f)
                lineTo(170f, 548f)
                lineTo(170f, 733f)
                close()
                moveTo(104f, 226f)
                lineTo(104f, 166f)
                lineTo(696f, 166f)
                lineTo(696f, 226f)
                lineTo(104f, 226f)
                close()
            }
        }.build()
        return _AddBusiness!!
    }

@Suppress("ObjectPropertyName")
private var _AddBusiness: ImageVector? = null
