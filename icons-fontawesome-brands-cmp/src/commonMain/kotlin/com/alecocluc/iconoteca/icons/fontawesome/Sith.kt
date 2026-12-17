package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Sith: ImageVector
    get() {
        if (_Sith != null) {
            return _Sith!!
        }
        _Sith = ImageVector.Builder(
            name = "Sith",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineToRelative(69.7f, 118.8f)
                lineToRelative(-58.9f, -11.5f)
                lineToRelative(69.8f, 91f)
                curveToRelative(-3f, 17f, -3f, 34.4f, 0f, 51.4f)
                lineToRelative(-69.8f, 91f)
                lineToRelative(58.9f, -11.5f)
                lineToRelative(-69.7f, 118.8f)
                lineToRelative(118.8f, -69.7f)
                lineToRelative(-11.5f, 58.9f)
                lineToRelative(91f, -69.8f)
                curveToRelative(17f, 3f, 34.5f, 3f, 51.5f, 0f)
                lineToRelative(91f, 69.8f)
                lineToRelative(-11.5f, -58.9f)
                lineToRelative(118.7f, 69.7f)
                lineToRelative(-69.7f, -118.8f)
                lineToRelative(58.9f, 11.5f)
                lineToRelative(-69.8f, -91f)
                curveToRelative(3f, -17f, 3f, -34.4f, 0f, -51.4f)
                lineToRelative(69.8f, -91f)
                lineToRelative(-58.9f, 11.5f)
                lineToRelative(69.7f, -118.8f)
                lineToRelative(-118.7f, 69.7f)
                lineToRelative(11.5f, -58.9f)
                lineToRelative(-91.1f, 69.9f)
                curveToRelative(-8.5f, -1.5f, -17.1f, -2.3f, -25.7f, -2.3f)
                reflectiveCurveToRelative(-17.2f, 0.8f, -25.7f, 2.3f)
                lineTo(107.2f, 42.8f)
                lineTo(118.8f, 101.7f)
                lineTo(0f, 32f)
                close()
                moveTo(224f, 380.2f)
                arcToRelative(124.2f, 124.2f, 0f, true, true, 0f, -248.4f)
                arcToRelative(124.2f, 124.2f, 0f, true, true, 0f, 248.4f)
                close()
                moveToRelative(0f, -211.8f)
                arcToRelative(87.6f, 87.6f, 0f, true, false, 0f, 175.1f)
                arcToRelative(87.6f, 87.6f, 0f, true, false, 0f, -175.1f)
                close()
            }
        }.build()
        return _Sith!!
    }

@Suppress("ObjectPropertyName")
private var _Sith: ImageVector? = null
