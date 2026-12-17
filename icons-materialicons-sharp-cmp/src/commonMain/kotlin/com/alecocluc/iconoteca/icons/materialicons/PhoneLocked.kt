package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhoneLocked: ImageVector
    get() {
        if (_PhoneLocked != null) {
            return _PhoneLocked!!
        }
        _PhoneLocked = ImageVector.Builder(
            name = "PhoneLocked",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 15f)
                lineToRelative(-5f, -1f)
                lineToRelative(-2.9f, 2.9f)
                curveToRelative(-2.5f, -1.43f, -4.57f, -3.5f, -6f, -6f)
                lineTo(10f, 8f)
                lineTo(9f, 3f)
                horizontalLineTo(3f)
                curveToRelative(0f, 3.28f, 0.89f, 6.35f, 2.43f, 9f)
                curveToRelative(1.58f, 2.73f, 3.85f, 4.99f, 6.57f, 6.57f)
                curveTo(14.65f, 20.1f, 17.72f, 21f, 21f, 21f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PhoneLocked!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLocked: ImageVector? = null
