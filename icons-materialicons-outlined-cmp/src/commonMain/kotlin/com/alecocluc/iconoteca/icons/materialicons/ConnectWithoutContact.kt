package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ConnectWithoutContact: ImageVector
    get() {
        if (_ConnectWithoutContact != null) {
            return _ConnectWithoutContact!!
        }
        _ConnectWithoutContact = ImageVector.Builder(
            name = "ConnectWithoutContact",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 14f)
                horizontalLineTo(9f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                verticalLineToRelative(2f)
                curveToRelative(-3.87f, 0f, -7f, 3.13f, -7f, 7f)
                close()
                moveToRelative(7f, -3f)
                verticalLineTo(9f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                close()
                moveTo(7f, 4f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.89f, -2f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.89f, 2f, -2f)
                close()
                moveToRelative(4.45f, 0.5f)
                horizontalLineToRelative(-2f)
                arcTo(2.99f, 2.99f, 0f, false, true, 6.5f, 7f)
                horizontalLineToRelative(-3f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                verticalLineTo(8.74f)
                arcToRelative(4.97f, 4.97f, 0f, false, false, 3.45f, -4.24f)
                close()
                moveTo(19f, 17f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                reflectiveCurveToRelative(-0.89f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.89f, -2f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                close()
                moveToRelative(1.5f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -2.95f, -2.5f)
                horizontalLineToRelative(-2f)
                arcTo(4.97f, 4.97f, 0f, false, false, 16f, 19.74f)
                verticalLineTo(22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _ConnectWithoutContact!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectWithoutContact: ImageVector? = null
