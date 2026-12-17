package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sports: ImageVector
    get() {
        if (_Sports != null) {
            return _Sports!!
        }
        _Sports = ImageVector.Builder(
            name = "Sports",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6f)
                horizontalLineToRelative(-9.77f)
                curveToRelative(-1.66f, 0f, -3.22f, 0.66f, -4.36f, 1.73f)
                curveTo(6.54f, 6.73f, 5.61f, 6f, 4.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                curveToRelative(0.21f, 0f, 0.41f, -0.03f, 0.61f, -0.08f)
                curveToRelative(-0.05f, 0.25f, -0.09f, 0.51f, -0.1f, 0.78f)
                arcToRelative(6.006f, 6.006f, 0f, false, false, 6.68f, 6.27f)
                curveToRelative(2.55f, -0.28f, 4.68f, -2.26f, 5.19f, -4.77f)
                curveToRelative(0.15f, -0.71f, 0.15f, -1.4f, 0.06f, -2.06f)
                curveToRelative(-0.09f, -0.6f, 0.38f, -1.13f, 0.99f, -1.13f)
                horizontalLineToRelative(2.76f)
                curveTo(21.56f, 10f, 22f, 9.55f, 22f, 9f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveTo(4.5f, 9f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                close()
                moveToRelative(6.5f, 6f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _Sports!!
    }

@Suppress("ObjectPropertyName")
private var _Sports: ImageVector? = null
