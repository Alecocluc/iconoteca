package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Spoke: ImageVector
    get() {
        if (_Spoke != null) {
            return _Spoke!!
        }
        _Spoke = ImageVector.Builder(
            name = "Spoke",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 420f)
                quadTo(418f, 420f, 374f, 376f)
                quadTo(330f, 332f, 330f, 270f)
                quadTo(330f, 207f, 374f, 163.5f)
                quadTo(418f, 120f, 480f, 120f)
                quadTo(543f, 120f, 586.5f, 163.5f)
                quadTo(630f, 207f, 630f, 270f)
                quadTo(630f, 332f, 586.5f, 376f)
                quadTo(543f, 420f, 480f, 420f)
                close()
                moveTo(270f, 840f)
                quadTo(208f, 840f, 164f, 796f)
                quadTo(120f, 752f, 120f, 690f)
                quadTo(120f, 627f, 164f, 583.5f)
                quadTo(208f, 540f, 270f, 540f)
                quadTo(333f, 540f, 376.5f, 583.5f)
                quadTo(420f, 627f, 420f, 690f)
                quadTo(420f, 752f, 376.5f, 796f)
                quadTo(333f, 840f, 270f, 840f)
                close()
                moveTo(690f, 840f)
                quadTo(628f, 840f, 584f, 796f)
                quadTo(540f, 752f, 540f, 690f)
                quadTo(540f, 627f, 584f, 583.5f)
                quadTo(628f, 540f, 690f, 540f)
                quadTo(753f, 540f, 796.5f, 583.5f)
                quadTo(840f, 627f, 840f, 690f)
                quadTo(840f, 752f, 796.5f, 796f)
                quadTo(753f, 840f, 690f, 840f)
                close()
            }
        }.build()
        return _Spoke!!
    }

@Suppress("ObjectPropertyName")
private var _Spoke: ImageVector? = null
