package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ScreenLockRotation: ImageVector
    get() {
        if (_ScreenLockRotation != null) {
            return _ScreenLockRotation!!
        }
        _ScreenLockRotation = ImageVector.Builder(
            name = "ScreenLockRotation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.41f, 11.36f)
                lineToRelative(-0.35f, -0.35f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.35f, 0.35f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-7.78f, -7.78f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(0.35f, 0.35f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-0.35f, -0.36f)
                curveToRelative(-0.79f, -0.79f, -2.03f, -0.79f, -2.82f, 0f)
                lineTo(5.57f, 7.82f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(7.78f, 7.78f)
                curveToRelative(0.79f, 0.79f, 2.03f, 0.79f, 2.82f, 0f)
                lineToRelative(4.24f, -4.24f)
                curveToRelative(0.79f, -0.78f, 0.79f, -2.05f, 0f, -2.83f)
                close()
                moveToRelative(-9.56f, 6.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineToRelative(1.53f)
                curveToRelative(-3.17f, -0.82f, -5.59f, -3.54f, -5.95f, -6.86f)
                arcToRelative(0.995f, 0.995f, 0f, false, false, -0.99f, -0.88f)
                curveToRelative(-0.6f, 0f, -1.07f, 0.53f, -1f, 1.12f)
                curveTo(2.62f, 18.11f, 6.87f, 22f, 12f, 22f)
                curveToRelative(0.59f, 0f, 1.17f, -0.06f, 1.73f, -0.16f)
                curveToRelative(0.4f, -0.07f, 0.55f, -0.56f, 0.27f, -0.85f)
                lineToRelative(-3.15f, -3.14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                verticalLineToRelative(-0.89f)
                curveToRelative(0f, -1f, -0.68f, -1.92f, -1.66f, -2.08f)
                arcTo(2f, 2f, 0f, false, false, 16f, 3f)
                verticalLineToRelative(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(1f, -6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _ScreenLockRotation!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenLockRotation: ImageVector? = null
