package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Stadium: ImageVector
    get() {
        if (_Stadium != null) {
            return _Stadium!!
        }
        _Stadium = ImageVector.Builder(
            name = "Stadium",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                lineTo(3f, 7f)
                verticalLineTo(3f)
                lineToRelative(4f, 2f)
                close()
                moveToRelative(11f, -2f)
                verticalLineToRelative(4f)
                lineToRelative(4f, -2f)
                lineToRelative(-4f, -2f)
                close()
                moveToRelative(-7f, -1f)
                verticalLineToRelative(4f)
                lineToRelative(4f, -2f)
                lineToRelative(-4f, -2f)
                close()
                moveToRelative(-6f, 8.04f)
                curveToRelative(1.38f, 0.49f, 3.77f, 0.96f, 7f, 0.96f)
                reflectiveCurveToRelative(5.62f, -0.47f, 7f, -0.96f)
                curveTo(19f, 9.86f, 16.22f, 9f, 12f, 9f)
                reflectiveCurveToRelative(-7f, 0.86f, -7f, 1.04f)
                close()
                moveTo(15f, 17f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.88f)
                curveToRelative(-4.06f, -0.39f, -7f, -1.54f, -7f, -2.88f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.66f, 4.48f, -3f, 10f, -3f)
                reflectiveCurveToRelative(10f, 1.34f, 10f, 3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.34f, -2.94f, 2.48f, -7f, 2.87f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _Stadium!!
    }

@Suppress("ObjectPropertyName")
private var _Stadium: ImageVector? = null
