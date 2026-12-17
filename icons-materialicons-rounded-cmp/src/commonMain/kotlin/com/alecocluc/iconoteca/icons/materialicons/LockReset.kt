package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LockReset: ImageVector
    get() {
        if (_LockReset != null) {
            return _LockReset!!
        }
        _LockReset = ImageVector.Builder(
            name = "LockReset",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.26f, 3f)
                arcTo(9.003f, 9.003f, 0f, false, false, 4f, 12f)
                horizontalLineTo(2.21f)
                curveToRelative(-0.45f, 0f, -0.67f, 0.54f, -0.35f, 0.85f)
                lineToRelative(2.79f, 2.79f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0f)
                lineToRelative(2.8f, -2.79f)
                curveToRelative(0.3f, -0.31f, 0.08f, -0.85f, -0.37f, -0.85f)
                horizontalLineTo(6f)
                curveToRelative(0f, -3.89f, 3.2f, -7.06f, 7.1f, -7f)
                curveToRelative(3.71f, 0.05f, 6.84f, 3.18f, 6.9f, 6.9f)
                curveToRelative(0.06f, 3.91f, -3.1f, 7.1f, -7f, 7.1f)
                curveToRelative(-1.59f, 0f, -3.05f, -0.53f, -4.23f, -1.43f)
                curveToRelative(-0.4f, -0.3f, -0.96f, -0.27f, -1.31f, 0.09f)
                curveToRelative(-0.43f, 0.43f, -0.39f, 1.14f, 0.09f, 1.5f)
                arcTo(8.971f, 8.971f, 0f, false, false, 13f, 21f)
                curveToRelative(5.06f, 0f, 9.14f, -4.17f, 9f, -9.25f)
                curveToRelative(-0.13f, -4.7f, -4.05f, -8.62f, -8.74f, -8.75f)
                close()
                moveTo(15f, 11f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _LockReset!!
    }

@Suppress("ObjectPropertyName")
private var _LockReset: ImageVector? = null
