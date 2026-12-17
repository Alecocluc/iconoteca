package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Inoreader: ImageVector
    get() {
        if (_Inoreader != null) {
            return _Inoreader!!
        }
        _Inoreader = ImageVector.Builder(
            name = "Inoreader",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(6.627f, 0f, 12f, 5.373f, 12f, 12f)
                reflectiveCurveToRelative(-5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                moveToRelative(3.6f, 4.8f)
                arcToRelative(3.6f, 3.6f, 0f, true, false, 0f, 7.2f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 0f, -7.2f)
            }
        }.build()
        return _Inoreader!!
    }

@Suppress("ObjectPropertyName")
private var _Inoreader: ImageVector? = null
