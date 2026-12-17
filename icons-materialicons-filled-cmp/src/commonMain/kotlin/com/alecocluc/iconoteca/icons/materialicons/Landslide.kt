package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Landslide: ImageVector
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
                moveToRelative(15.47f, 13.79f)
                lineToRelative(-2.58f, -1.03f)
                lineTo(6f, 15.05f)
                lineToRelative(-4f, -1.54f)
                verticalLineToRelative(2.1f)
                lineToRelative(4f, 1.34f)
                close()
                moveToRelative(-4.9f, -2.37f)
                lineTo(8f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.61f)
                lineToRelative(4f, 1.34f)
                close()
                moveTo(6f, 19.05f)
                lineToRelative(-4f, -1.33f)
                verticalLineTo(22f)
                horizontalLineToRelative(20f)
                lineToRelative(-4.97f, -6.62f)
                close()
                moveTo(17f, 6f)
                verticalLineTo(1f)
                lineToRelative(-5f, -1f)
                lineToRelative(-3f, 2f)
                verticalLineToRelative(4f)
                lineToRelative(3f, 2f)
                close()
                moveToRelative(1.5f, 1f)
                lineTo(16f, 9f)
                verticalLineToRelative(3f)
                lineToRelative(2.5f, 2f)
                lineToRelative(4.5f, -2f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Landslide!!
    }

@Suppress("ObjectPropertyName")
private var _Landslide: ImageVector? = null
