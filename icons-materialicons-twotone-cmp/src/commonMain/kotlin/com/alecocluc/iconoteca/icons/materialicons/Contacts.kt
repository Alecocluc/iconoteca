package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Contacts: ImageVector
    get() {
        if (_Contacts != null) {
            return _Contacts!!
        }
        _Contacts = ImageVector.Builder(
            name = "Contacts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(6f)
                close()
                moveToRelative(-8f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(5f, 10f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1.01f)
                curveTo(7f, 13.9f, 10.31f, 13f, 12f, 13f)
                reflectiveCurveToRelative(5f, 0.9f, 5f, 2.99f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 20f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 22f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(8f, -10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0f, -3.5f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(0f, 4.5f)
                curveToRelative(-1.69f, 0f, -5f, 0.9f, -5f, 2.99f)
                verticalLineTo(17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-1.01f)
                curveTo(17f, 13.9f, 13.69f, 13f, 12f, 13f)
                close()
                moveToRelative(-3.19f, 2.5f)
                curveToRelative(0.61f, -0.52f, 2.03f, -1f, 3.19f, -1f)
                curveToRelative(1.17f, 0f, 2.59f, 0.48f, 3.2f, 1f)
                horizontalLineTo(8.81f)
                close()
            }
        }.build()
        return _Contacts!!
    }

@Suppress("ObjectPropertyName")
private var _Contacts: ImageVector? = null
