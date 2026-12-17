package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Facepunch: ImageVector
    get() {
        if (_Facepunch != null) {
            return _Facepunch!!
        }
        _Facepunch = ImageVector.Builder(
            name = "Facepunch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.388f, 0f, 0f, 5.388f, 0f, 12f)
                reflectiveCurveToRelative(5.388f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.388f, 12f, -12f)
                reflectiveCurveTo(18.629f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 21.314f)
                curveToRelative(-5.133f, 0f, -9.297f, -4.164f, -9.297f, -9.297f)
                reflectiveCurveTo(6.867f, 2.72f, 12f, 2.72f)
                reflectiveCurveToRelative(9.297f, 4.164f, 9.297f, 9.297f)
                reflectiveCurveToRelative(-4.164f, 9.297f, -9.297f, 9.297f)
                close()
                moveTo(10.028f, 12f)
                lineToRelative(1.48f, 1.479f)
                lineToRelative(-1.922f, 1.92f)
                lineToRelative(-1.478f, -1.478f)
                lineToRelative(-1.428f, 1.444f)
                lineToRelative(-1.92f, -1.92f)
                lineTo(6.203f, 12f)
                lineToRelative(-1.377f, -1.377f)
                lineToRelative(1.92f, -1.904f)
                lineToRelative(1.36f, 1.377f)
                lineToRelative(1.411f, -1.41f)
                lineToRelative(1.921f, 1.903f)
                lineTo(10.03f, 12f)
                close()
                moveToRelative(9.162f, -1.462f)
                lineToRelative(-1.411f, 1.411f)
                lineToRelative(1.479f, 1.479f)
                lineToRelative(-1.92f, 1.904f)
                lineToRelative(-1.48f, -1.48f)
                lineToRelative(-1.444f, 1.446f)
                lineToRelative(-1.904f, -1.921f)
                lineToRelative(1.445f, -1.428f)
                lineToRelative(-1.377f, -1.377f)
                lineToRelative(1.904f, -1.92f)
                lineToRelative(1.376f, 1.376f)
                lineToRelative(1.411f, -1.41f)
                lineToRelative(1.92f, 1.92f)
                close()
            }
        }.build()
        return _Facepunch!!
    }

@Suppress("ObjectPropertyName")
private var _Facepunch: ImageVector? = null
