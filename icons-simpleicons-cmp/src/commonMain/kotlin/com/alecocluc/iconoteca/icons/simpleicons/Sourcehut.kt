package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sourcehut: ImageVector
    get() {
        if (_Sourcehut != null) {
            return _Sourcehut!!
        }
        _Sourcehut = ImageVector.Builder(
            name = "Sourcehut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.371f, 0f, 0f, 5.371f, 0f, 12f)
                reflectiveCurveToRelative(5.371f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.371f, 12f, -12f)
                reflectiveCurveTo(18.629f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 21.677f)
                arcTo(9.675f, 9.675f, 0f, false, true, 2.323f, 12f)
                arcTo(9.675f, 9.675f, 0f, false, true, 12f, 2.323f)
                arcTo(9.675f, 9.675f, 0f, false, true, 21.677f, 12f)
                arcTo(9.675f, 9.675f, 0f, false, true, 12f, 21.677f)
                close()
            }
        }.build()
        return _Sourcehut!!
    }

@Suppress("ObjectPropertyName")
private var _Sourcehut: ImageVector? = null
