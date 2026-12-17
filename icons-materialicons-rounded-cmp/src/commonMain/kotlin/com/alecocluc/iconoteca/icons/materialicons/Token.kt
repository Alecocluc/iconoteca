package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Token: ImageVector
    get() {
        if (_Token != null) {
            return _Token!!
        }
        _Token = ImageVector.Builder(
            name = "Token",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.97f, 2.54f)
                curveToRelative(-0.6f, -0.34f, -1.34f, -0.34f, -1.94f, 0f)
                lineToRelative(-7f, 3.89f)
                lineTo(9.1f, 9.24f)
                curveTo(9.83f, 8.48f, 10.86f, 8f, 12f, 8f)
                reflectiveCurveToRelative(2.17f, 0.48f, 2.9f, 1.24f)
                lineToRelative(5.07f, -2.82f)
                lineToRelative(-7f, -3.88f)
                close()
                moveTo(10f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveTo(3f, 8.14f)
                lineToRelative(5.13f, 2.85f)
                curveToRelative(-0.09f, 0.32f, -0.13f, 0.66f, -0.13f, 1.01f)
                curveToRelative(0f, 1.86f, 1.27f, 3.43f, 3f, 3.87f)
                verticalLineToRelative(5.57f)
                lineToRelative(-6.97f, -3.87f)
                arcTo(1.986f, 1.986f, 0f, false, true, 3f, 15.82f)
                verticalLineTo(8.14f)
                close()
                moveToRelative(10f, 13.3f)
                verticalLineToRelative(-5.57f)
                curveToRelative(1.73f, -0.44f, 3f, -2.01f, 3f, -3.87f)
                curveToRelative(0f, -0.35f, -0.04f, -0.69f, -0.13f, -1.01f)
                lineTo(21f, 8.14f)
                verticalLineToRelative(7.68f)
                curveToRelative(0f, 0.73f, -0.39f, 1.4f, -1.03f, 1.75f)
                lineTo(13f, 21.44f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
