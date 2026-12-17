package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LockReset: ImageVector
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
                moveTo(13f, 3f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                curveToRelative(0f, 0.06f, 0.01f, 0.12f, 0.01f, 0.19f)
                lineToRelative(-1.84f, -1.84f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(5f, 16f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.82f, 1.82f)
                curveToRelative(0f, -0.06f, -0.01f, -0.11f, -0.01f, -0.17f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                reflectiveCurveToRelative(-3.14f, 7f, -7f, 7f)
                curveToRelative(-1.9f, 0f, -3.62f, -0.76f, -4.88f, -1.99f)
                lineTo(6.7f, 18.42f)
                arcTo(8.982f, 8.982f, 0f, false, false, 13f, 21f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -18f)
                close()
                moveToRelative(2f, 8f)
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
