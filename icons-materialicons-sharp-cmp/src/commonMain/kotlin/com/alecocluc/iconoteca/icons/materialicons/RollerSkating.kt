package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RollerSkating: ImageVector
    get() {
        if (_RollerSkating != null) {
            return _RollerSkating!!
        }
        _RollerSkating = ImageVector.Builder(
            name = "RollerSkating",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 16f)
                lineToRelative(-0.01f, -6f)
                lineToRelative(-5.71f, -1.43f)
                arcTo(3f, 3f, 0f, false, true, 12.32f, 7f)
                horizontalLineTo(9f)
                verticalLineTo(6f)
                horizontalLineToRelative(3.02f)
                lineTo(12f, 5f)
                horizontalLineTo(9f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(16f)
                close()
                moveTo(5f, 23f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
                moveToRelative(-7f, 0f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _RollerSkating!!
    }

@Suppress("ObjectPropertyName")
private var _RollerSkating: ImageVector? = null
