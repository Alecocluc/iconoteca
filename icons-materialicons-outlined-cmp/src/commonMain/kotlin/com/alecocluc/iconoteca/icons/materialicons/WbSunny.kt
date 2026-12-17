package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WbSunny: ImageVector
    get() {
        if (_WbSunny != null) {
            return _WbSunny!!
        }
        _WbSunny = ImageVector.Builder(
            name = "WbSunny",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.76f, 4.84f)
                lineToRelative(-1.8f, -1.79f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(1.79f, 1.79f)
                close()
                moveTo(1f, 10.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
                moveTo(11f, 0.55f)
                horizontalLineToRelative(2f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(8.04f, 2.495f)
                lineToRelative(1.408f, 1.407f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(-1.407f, -1.408f)
                close()
                moveToRelative(-1.8f, 15.115f)
                lineToRelative(1.79f, 1.8f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.8f, -1.79f)
                close()
                moveTo(20f, 10.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-8f, -5f)
                curveToRelative(-3.31f, 0f, -6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                reflectiveCurveToRelative(1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                close()
                moveToRelative(-1f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.95f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-7.45f, -0.96f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.79f, -1.8f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _WbSunny!!
    }

@Suppress("ObjectPropertyName")
private var _WbSunny: ImageVector? = null
