package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Landslide: ImageVector
    get() {
        if (_Landslide != null) {
            return _Landslide!!
        }
        _Landslide = ImageVector.Builder(
            name = "Landslide",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12f)
                lineTo(8f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(20f)
                lineToRelative(-6f, -8f)
                lineToRelative(-5f, -2f)
                close()
                moveToRelative(1.53f, 2.77f)
                lineTo(6f, 16.95f)
                lineToRelative(-2f, -0.67f)
                verticalLineToRelative(-1.89f)
                lineToRelative(2f, 0.67f)
                lineToRelative(3.95f, -1.32f)
                lineToRelative(2.58f, 1.03f)
                close()
                moveTo(7f, 10f)
                lineToRelative(1.57f, 2.09f)
                lineToRelative(-2.57f, 0.86f)
                lineToRelative(-2f, -0.67f)
                verticalLineTo(10f)
                horizontalLineToRelative(3f)
                close()
                moveTo(4f, 20f)
                verticalLineToRelative(-1.61f)
                lineToRelative(2f, 0.67f)
                lineToRelative(9.03f, -3.01f)
                lineTo(18f, 20f)
                horizontalLineTo(4f)
                close()
                moveTo(17f, 6f)
                verticalLineTo(1f)
                lineToRelative(-5f, -1f)
                lineToRelative(-3f, 2f)
                verticalLineToRelative(4f)
                lineToRelative(3f, 2f)
                lineToRelative(5f, -2f)
                close()
                moveToRelative(-6f, -2.93f)
                lineToRelative(1.42f, -0.95f)
                lineToRelative(2.58f, 0.52f)
                verticalLineToRelative(2.01f)
                lineToRelative(-2.77f, 1.11f)
                lineTo(11f, 4.93f)
                verticalLineTo(3.07f)
                close()
                moveTo(18.5f, 7f)
                lineTo(16f, 9f)
                verticalLineToRelative(3f)
                lineToRelative(2.5f, 2f)
                lineToRelative(4.5f, -2f)
                verticalLineTo(8f)
                lineToRelative(-4.5f, -1f)
                close()
                moveToRelative(2.5f, 3.7f)
                lineToRelative(-2.2f, 0.98f)
                lineToRelative(-0.8f, -0.64f)
                verticalLineTo(9.96f)
                lineToRelative(1f, -0.8f)
                lineToRelative(2f, 0.44f)
                verticalLineToRelative(1.1f)
                close()
            }
        }.build()
        return _Landslide!!
    }

@Suppress("ObjectPropertyName")
private var _Landslide: ImageVector? = null
