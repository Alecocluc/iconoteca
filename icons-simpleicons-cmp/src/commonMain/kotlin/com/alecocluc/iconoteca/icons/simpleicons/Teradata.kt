package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Teradata: ImageVector
    get() {
        if (_Teradata != null) {
            return _Teradata!!
        }
        _Teradata = ImageVector.Builder(
            name = "Teradata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5f, 0f, 0f, 5.65f, 0f, 12.08f)
                curveTo(0f, 18.83f, 5f, 24f, 12f, 24f)
                reflectiveCurveTo(24f, 18.83f, 24f, 12.08f)
                curveTo(24f, 5.65f, 19f, 0f, 12f, 0f)
                moveTo(8.47f, 3.44f)
                horizontalLineTo(11.97f)
                verticalLineTo(6.7f)
                horizontalLineTo(15.55f)
                verticalLineTo(9.56f)
                horizontalLineTo(11.97f)
                verticalLineTo(14.78f)
                curveTo(11.97f, 16.36f, 12.74f, 17.05f, 13.9f, 17.05f)
                curveTo(14.32f, 17.05f, 14.88f, 16.93f, 15.41f, 16.73f)
                curveTo(15.79f, 17.73f, 16.46f, 18.63f, 17.18f, 19.35f)
                arcTo(7f, 7f, 0f, false, true, 13.66f, 20.32f)
                curveTo(10.54f, 20.32f, 8.47f, 18.67f, 8.47f, 15.04f)
                verticalLineTo(3.45f)
                close()
            }
        }.build()
        return _Teradata!!
    }

@Suppress("ObjectPropertyName")
private var _Teradata: ImageVector? = null
