package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wikimediafoundation: ImageVector
    get() {
        if (_Wikimediafoundation != null) {
            return _Wikimediafoundation!!
        }
        _Wikimediafoundation = ImageVector.Builder(
            name = "Wikimediafoundation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.074f, 3.126f)
                curveTo(22.486f, 5.321f, 24f, 8.485f, 24f, 12f)
                curveToRelative(0f, 6.623f, -5.377f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.623f, 0f, 12f)
                curveToRelative(0f, -3.515f, 1.514f, -6.679f, 3.926f, -8.874f)
                lineToRelative(2.265f, 2.265f)
                curveTo(4.358f, 7.005f, 3.2f, 9.368f, 3.2f, 12f)
                curveToRelative(0f, 4.857f, 3.943f, 8.8f, 8.8f, 8.8f)
                reflectiveCurveToRelative(8.8f, -3.943f, 8.8f, -8.8f)
                curveToRelative(0f, -2.632f, -1.158f, -4.995f, -2.991f, -6.609f)
                close()
                moveToRelative(-3.399f, 3.399f)
                curveTo(18.22f, 7.846f, 19.2f, 9.81f, 19.2f, 12f)
                curveToRelative(0f, 3.703f, -2.802f, 6.757f, -6.4f, 7.156f)
                verticalLineTo(10.4f)
                close()
                moveTo(11.2f, 19.156f)
                curveTo(7.602f, 18.757f, 4.8f, 15.703f, 4.8f, 12f)
                curveToRelative(0f, -2.19f, 0.98f, -4.154f, 2.525f, -5.475f)
                lineTo(11.2f, 10.4f)
                close()
                moveTo(12f, 0f)
                curveToRelative(2.208f, 0f, 4f, 1.792f, 4f, 4f)
                reflectiveCurveToRelative(-1.792f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.792f, -4f, -4f)
                reflectiveCurveToRelative(1.792f, -4f, 4f, -4f)
            }
        }.build()
        return _Wikimediafoundation!!
    }

@Suppress("ObjectPropertyName")
private var _Wikimediafoundation: ImageVector? = null
