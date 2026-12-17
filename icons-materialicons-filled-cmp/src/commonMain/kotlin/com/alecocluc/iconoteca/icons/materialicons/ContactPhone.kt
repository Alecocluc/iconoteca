package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ContactPhone: ImageVector
    get() {
        if (_ContactPhone != null) {
            return _ContactPhone!!
        }
        _ContactPhone = ImageVector.Builder(
            name = "ContactPhone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineTo(2f)
                curveTo(0.9f, 3f, 0f, 3.9f, 0f, 5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(20f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(24f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(8f, 6f)
                curveToRelative(1.66f, 0f, 3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                close()
                moveToRelative(6f, 12f)
                horizontalLineTo(2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2f, 4f, -3.1f, 6f, -3.1f)
                reflectiveCurveToRelative(6f, 1.1f, 6f, 3.1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(3.85f, -4f)
                horizontalLineToRelative(1.64f)
                lineTo(21f, 16f)
                lineToRelative(-1.99f, 1.99f)
                arcTo(7.512f, 7.512f, 0f, false, true, 16.28f, 14f)
                curveToRelative(-0.18f, -0.64f, -0.28f, -1.31f, -0.28f, -2f)
                reflectiveCurveToRelative(0.1f, -1.36f, 0.28f, -2f)
                arcToRelative(7.474f, 7.474f, 0f, false, true, 2.73f, -3.99f)
                lineTo(21f, 8f)
                lineToRelative(-1.51f, 2f)
                horizontalLineToRelative(-1.64f)
                curveToRelative(-0.22f, 0.63f, -0.35f, 1.3f, -0.35f, 2f)
                reflectiveCurveToRelative(0.13f, 1.37f, 0.35f, 2f)
                close()
            }
        }.build()
        return _ContactPhone!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPhone: ImageVector? = null
