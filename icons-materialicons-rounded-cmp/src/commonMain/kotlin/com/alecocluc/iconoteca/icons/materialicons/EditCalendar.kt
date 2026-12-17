package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EditCalendar: ImageVector
    get() {
        if (_EditCalendar != null) {
            return _EditCalendar!!
        }
        _EditCalendar = ImageVector.Builder(
            name = "EditCalendar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                lineToRelative(0.01f, -14f)
                curveToRelative(0f, -1.1f, 0.88f, -2f, 1.99f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(10.13f, -5.01f)
                lineToRelative(0.71f, -0.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(2.12f, 2.12f)
                close()
                moveToRelative(-0.71f, 0.71f)
                lineToRelative(-5.01f, 5.01f)
                curveToRelative(-0.18f, 0.18f, -0.44f, 0.29f, -0.7f, 0.29f)
                horizontalLineTo(14.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-1.21f)
                curveToRelative(0f, -0.27f, 0.11f, -0.52f, 0.29f, -0.71f)
                lineToRelative(5.01f, -5.01f)
                lineToRelative(2.12f, 2.13f)
                close()
            }
        }.build()
        return _EditCalendar!!
    }

@Suppress("ObjectPropertyName")
private var _EditCalendar: ImageVector? = null
