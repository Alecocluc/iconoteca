package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zendesk: ImageVector
    get() {
        if (_Zendesk != null) {
            return _Zendesk!!
        }
        _Zendesk = ImageVector.Builder(
            name = "Zendesk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.914f, 2.904f)
                verticalLineTo(16.29f)
                lineTo(24f, 2.905f)
                horizontalLineTo(12.914f)
                close()
                moveTo(0f, 2.906f)
                curveTo(0f, 5.966f, 2.483f, 8.45f, 5.543f, 8.45f)
                reflectiveCurveToRelative(5.542f, -2.484f, 5.543f, -5.544f)
                horizontalLineTo(0f)
                close()
                moveToRelative(11.086f, 4.807f)
                lineTo(0f, 21.096f)
                horizontalLineToRelative(11.086f)
                verticalLineTo(7.713f)
                close()
                moveToRelative(7.37f, 7.84f)
                curveToRelative(-3.063f, 0f, -5.542f, 2.48f, -5.542f, 5.543f)
                horizontalLineTo(24f)
                curveToRelative(0f, -3.06f, -2.48f, -5.543f, -5.543f, -5.543f)
                close()
            }
        }.build()
        return _Zendesk!!
    }

@Suppress("ObjectPropertyName")
private var _Zendesk: ImageVector? = null
