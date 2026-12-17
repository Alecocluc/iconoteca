package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Person3: ImageVector
    get() {
        if (_Person3 != null) {
            return _Person3!!
        }
        _Person3 = ImageVector.Builder(
            name = "Person3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.39f, 14.56f)
                curveTo(16.71f, 13.7f, 14.53f, 13f, 12f, 13f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 17.22f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(10f, 12f)
                horizontalLineToRelative(4f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                curveToRelative(0f, -0.73f, -0.27f, -1.4f, -0.71f, -1.92f)
                curveToRelative(0.13f, -0.33f, 0.21f, -0.7f, 0.21f, -1.08f)
                arcToRelative(3f, 3f, 0f, false, false, -1.86f, -2.77f)
                curveTo(14f, 2.48f, 13.06f, 2f, 12f, 2f)
                reflectiveCurveToRelative(-2f, 0.48f, -2.64f, 1.23f)
                arcTo(3f, 3f, 0f, false, false, 7.5f, 6f)
                curveToRelative(0f, 0.38f, 0.08f, 0.75f, 0.21f, 1.08f)
                curveTo(7.27f, 7.6f, 7f, 8.27f, 7f, 9f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                close()
            }
        }.build()
        return _Person3!!
    }

@Suppress("ObjectPropertyName")
private var _Person3: ImageVector? = null
