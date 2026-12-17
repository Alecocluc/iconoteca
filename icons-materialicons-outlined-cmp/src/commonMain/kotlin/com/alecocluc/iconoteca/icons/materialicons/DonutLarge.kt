package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DonutLarge: ImageVector
    get() {
        if (_DonutLarge != null) {
            return _DonutLarge!!
        }
        _DonutLarge = ImageVector.Builder(
            name = "DonutLarge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 5.08f)
                arcTo(7f, 7f, 0f, false, true, 18.92f, 11f)
                horizontalLineToRelative(3.03f)
                curveToRelative(-0.47f, -4.72f, -4.23f, -8.48f, -8.95f, -8.95f)
                verticalLineToRelative(3.03f)
                close()
                moveTo(18.92f, 13f)
                arcTo(7f, 7f, 0f, false, true, 13f, 18.92f)
                verticalLineToRelative(3.03f)
                curveToRelative(4.72f, -0.47f, 8.48f, -4.23f, 8.95f, -8.95f)
                horizontalLineToRelative(-3.03f)
                close()
                moveTo(11f, 18.92f)
                curveToRelative(-3.39f, -0.49f, -6f, -3.4f, -6f, -6.92f)
                reflectiveCurveToRelative(2.61f, -6.43f, 6f, -6.92f)
                verticalLineTo(2.05f)
                curveToRelative(-5.05f, 0.5f, -9f, 4.76f, -9f, 9.95f)
                curveToRelative(0f, 5.19f, 3.95f, 9.45f, 9f, 9.95f)
                verticalLineToRelative(-3.03f)
                close()
            }
        }.build()
        return _DonutLarge!!
    }

@Suppress("ObjectPropertyName")
private var _DonutLarge: ImageVector? = null
