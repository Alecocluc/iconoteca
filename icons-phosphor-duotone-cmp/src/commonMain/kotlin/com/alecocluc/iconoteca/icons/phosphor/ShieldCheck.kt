package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldCheck: ImageVector
    get() {
        if (_ShieldCheck != null) {
            return _ShieldCheck!!
        }
        _ShieldCheck = ImageVector.Builder(
            name = "ShieldCheck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 84.18f, -71.31f, 112.07f, -85.54f, 116.8f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -4.92f, 0f)
                curveTo(111.31f, 226.86f, 40f, 199f, 40f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.78f)
                curveToRelative(0f, 89.61f, 75.82f, 119.34f, 91f, 124.39f)
                arcToRelative(15.53f, 15.53f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.78f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(0f, 74.79f)
                curveToRelative(0f, 78.42f, -66.35f, 104.62f, -80f, 109.18f)
                curveToRelative(-13.53f, -4.51f, -80f, -30.69f, -80f, -109.18f)
                verticalLineTo(56f)
                horizontalLineTo(208f)
                close()
                moveTo(82.34f, 141.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(112f, 148.68f)
                lineToRelative(50.34f, -50.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
            }
        }.build()
        return _ShieldCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheck: ImageVector? = null
