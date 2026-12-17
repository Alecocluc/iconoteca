package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PhonelinkOff: ImageVector
    get() {
        if (_PhonelinkOff != null) {
            return _PhonelinkOff!!
        }
        _PhonelinkOff = ImageVector.Builder(
            name = "PhonelinkOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 19f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3.61f)
                lineToRelative(2f, 2f)
                verticalLineTo(10f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-1.61f)
                lineToRelative(2.93f, 2.93f)
                curveToRelative(0.39f, -0.13f, 0.68f, -0.49f, 0.68f, -0.93f)
                close()
                moveTo(21f, 6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(7.39f)
                lineToRelative(2f, 2f)
                horizontalLineTo(21f)
                close()
                moveTo(1.36f, 2.21f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(1.11f, 1.11f)
                curveTo(2.18f, 5.08f, 2f, 5.52f, 2f, 6f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(0.67f, 20f, 1.5f, 20f)
                horizontalLineToRelative(16.23f)
                lineToRelative(1.64f, 1.64f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.77f, 2.21f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveTo(4f, 17f)
                verticalLineTo(6.27f)
                lineTo(14.73f, 17f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _PhonelinkOff!!
    }

@Suppress("ObjectPropertyName")
private var _PhonelinkOff: ImageVector? = null
