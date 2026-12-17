package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Elderly: ImageVector
    get() {
        if (_Elderly != null) {
            return _Elderly!!
        }
        _Elderly = ImageVector.Builder(
            name = "Elderly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 5.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(6.5f, 7f)
                verticalLineTo(23f)
                horizontalLineToRelative(-1f)
                verticalLineTo(12.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.69f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.51f, -2.52f)
                curveToRelative(-0.31f, 0.87f, -0.49f, 1.78f, -0.49f, 2.71f)
                curveToRelative(0f, 0.23f, 0.02f, 0.46f, 0.03f, 0.69f)
                lineTo(15f, 16.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                lineToRelative(-1.78f, -2.54f)
                lineTo(11f, 19f)
                lineToRelative(-3f, 4f)
                lineToRelative(-1.6f, -1.2f)
                lineTo(9f, 18.33f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.15f, 0.18f, -2.29f, 0.5f, -3.39f)
                lineToRelative(-1.5f, 0.85f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineTo(9.3f)
                lineToRelative(5.4f, -3.07f)
                verticalLineToRelative(0.01f)
                arcToRelative(2f, 2f, 0f, false, true, 1.94f, 0.03f)
                curveToRelative(0.36f, 0.21f, 0.63f, 0.51f, 0.8f, 0.85f)
                lineToRelative(0.79f, 1.67f)
                arcTo(3.987f, 3.987f, 0f, false, false, 18.5f, 11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _Elderly!!
    }

@Suppress("ObjectPropertyName")
private var _Elderly: ImageVector? = null
