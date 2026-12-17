package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Doorbell: ImageVector
    get() {
        if (_Doorbell != null) {
            return _Doorbell!!
        }
        _Doorbell = ImageVector.Builder(
            name = "Doorbell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 16.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                close()
                moveToRelative(4f, -1.5f)
                verticalLineToRelative(-2.34f)
                curveToRelative(0f, -1.54f, -0.81f, -2.82f, -2.25f, -3.16f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                verticalLineToRelative(0.25f)
                curveTo(9.82f, 9.84f, 9f, 11.12f, 9f, 12.66f)
                verticalLineTo(15f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-3f, -9.5f)
                lineTo(6f, 10f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-9f)
                lineToRelative(-6f, -4.5f)
                moveTo(12f, 3f)
                lineToRelative(8f, 6f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                lineToRelative(8f, -6f)
                close()
            }
        }.build()
        return _Doorbell!!
    }

@Suppress("ObjectPropertyName")
private var _Doorbell: ImageVector? = null
