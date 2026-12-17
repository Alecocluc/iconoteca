package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldWarning: ImageVector
    get() {
        if (_ShieldWarning != null) {
            return _ShieldWarning!!
        }
        _ShieldWarning = ImageVector.Builder(
            name = "ShieldWarning",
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
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.62f, 75.82f, 119.34f, 91f, 124.38f)
                arcToRelative(15.44f, 15.44f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.77f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(0f, 74.79f)
                curveToRelative(0f, 78.42f, -66.34f, 104.62f, -80f, 109.18f)
                curveToRelative(-13.53f, -4.5f, -80f, -30.68f, -80f, -109.18f)
                verticalLineTo(56f)
                lineToRelative(160f, 0f)
                close()
                moveTo(120f, 136f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(-4f, 36f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 172f)
                close()
            }
        }.build()
        return _ShieldWarning!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWarning: ImageVector? = null
