package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Recommend: ImageVector
    get() {
        if (_Recommend != null) {
            return _Recommend!!
        }
        _Recommend = ImageVector.Builder(
            name = "Recommend",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(6f, 10.05f)
                lineTo(15.46f, 18f)
                horizontalLineTo(7f)
                verticalLineToRelative(-7.56f)
                lineTo(12f, 5f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(0.53f)
                lineTo(12.41f, 10f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.05f)
                close()
            }
        }.build()
        return _Recommend!!
    }

@Suppress("ObjectPropertyName")
private var _Recommend: ImageVector? = null
