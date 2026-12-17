package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Apollographql: ImageVector
    get() {
        if (_Apollographql != null) {
            return _Apollographql!!
        }
        _Apollographql = ImageVector.Builder(
            name = "Apollographql",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.373f, 0f, 12f)
                curveTo(0f, 18.628f, 5.372f, 24f, 12f, 24f)
                curveTo(18.627f, 24f, 24f, 18.628f, 24f, 12f)
                arcTo(12.014f, 12.014f, 0f, false, false, 23.527f, 8.657f)
                arcTo(0.6f, 0.6f, 0f, false, false, 22.4f, 9.066f)
                horizontalLineTo(22.398f)
                curveTo(22.663f, 10.009f, 22.8f, 10.994f, 22.8f, 12f)
                arcTo(10.73f, 10.73f, 0f, false, true, 19.637f, 19.637f)
                arcTo(10.729f, 10.729f, 0f, false, true, 12f, 22.8f)
                arcTo(10.73f, 10.73f, 0f, false, true, 4.363f, 19.637f)
                arcTo(10.728f, 10.728f, 0f, false, true, 1.2f, 12f)
                arcTo(10.73f, 10.73f, 0f, false, true, 4.363f, 4.363f)
                arcTo(10.728f, 10.728f, 0f, false, true, 12f, 1.2f)
                curveTo(14.576f, 1.2f, 17.013f, 2.096f, 18.958f, 3.74f)
                arcTo(1.466f, 1.466f, 0f, true, false, 19.82f, 2.9f)
                arcTo(11.953f, 11.953f, 0f, false, false, 12f, 0f)
                close()
                moveTo(10.56f, 5.88f)
                lineTo(6.36f, 16.782f)
                horizontalLineTo(8.99f)
                lineTo(9.677f, 14.934f)
                horizontalLineTo(13.646f)
                lineTo(12.927f, 12.892f)
                horizontalLineTo(10.314f)
                lineTo(12.014f, 8.201f)
                lineTo(15.038f, 16.781f)
                horizontalLineTo(17.669f)
                lineTo(13.47f, 5.88f)
                close()
            }
        }.build()
        return _Apollographql!!
    }

@Suppress("ObjectPropertyName")
private var _Apollographql: ImageVector? = null
