package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PinInvoke: ImageVector
    get() {
        if (_PinInvoke != null) {
            return _PinInvoke!!
        }
        _PinInvoke = ImageVector.Builder(
            name = "PinInvoke",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                close()
                moveTo(9.34f, 12f)
                horizontalLineToRelative(2.24f)
                lineToRelative(-2.95f, 2.95f)
                lineToRelative(1.41f, 1.41f)
                lineTo(13f, 13.42f)
                verticalLineToRelative(2.24f)
                horizontalLineToRelative(2f)
                verticalLineTo(10f)
                horizontalLineTo(9.34f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _PinInvoke!!
    }

@Suppress("ObjectPropertyName")
private var _PinInvoke: ImageVector? = null
