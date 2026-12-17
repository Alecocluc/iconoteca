package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CropRotate: ImageVector
    get() {
        if (_CropRotate != null) {
            return _CropRotate!!
        }
        _CropRotate = ImageVector.Builder(
            name = "CropRotate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.95f, 24f)
                curveToRelative(0.23f, 0f, 0.44f, -0.02f, 0.66f, -0.03f)
                lineTo(8.8f, 20.15f)
                lineToRelative(-1.33f, 1.34f)
                curveTo(4.2f, 19.93f, 1.86f, 16.76f, 1.5f, 13f)
                horizontalLineTo(0f)
                curveToRelative(0.51f, 6.16f, 5.66f, 11f, 11.95f, 11f)
                close()
                moveToRelative(0.1f, -24f)
                curveToRelative(-0.23f, 0f, -0.44f, 0.02f, -0.66f, 0.04f)
                lineToRelative(3.81f, 3.81f)
                lineToRelative(1.33f, -1.33f)
                curveTo(19.8f, 4.07f, 22.14f, 7.24f, 22.5f, 11f)
                horizontalLineTo(24f)
                curveToRelative(-0.51f, -6.16f, -5.66f, -11f, -11.95f, -11f)
                close()
                moveTo(16f, 6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(2f, 12f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _CropRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CropRotate: ImageVector? = null
