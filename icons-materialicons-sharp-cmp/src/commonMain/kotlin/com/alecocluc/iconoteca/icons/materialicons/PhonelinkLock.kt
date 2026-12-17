package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhonelinkLock: ImageVector
    get() {
        if (_PhonelinkLock != null) {
            return _PhonelinkLock!!
        }
        _PhonelinkLock = ImageVector.Builder(
            name = "PhonelinkLock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                close()
                moveTo(10.8f, 11f)
                verticalLineTo(9.5f)
                curveTo(10.8f, 8.1f, 9.4f, 7f, 8f, 7f)
                reflectiveCurveTo(5.2f, 8.1f, 5.2f, 9.5f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-1.2f)
                close()
                moveToRelative(-1.3f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.8f, 0.7f, -1.3f, 1.5f, -1.3f)
                reflectiveCurveToRelative(1.5f, 0.5f, 1.5f, 1.3f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _PhonelinkLock!!
    }

@Suppress("ObjectPropertyName")
private var _PhonelinkLock: ImageVector? = null
