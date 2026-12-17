package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Cable: ImageVector
    get() {
        if (_Cable != null) {
            return _Cable!!
        }
        _Cable = ImageVector.Builder(
            name = "Cable",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.91f)
                curveToRelative(0f, 1.04f, -0.76f, 1.98f, -1.79f, 2.08f)
                curveToRelative(-1.2f, 0.12f, -2.21f, -0.82f, -2.21f, -1.99f)
                verticalLineTo(7.14f)
                curveToRelative(0f, -2.13f, -1.61f, -3.99f, -3.74f, -4.13f)
                arcTo(3.993f, 3.993f, 0f, false, false, 5f, 7f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(7f)
                verticalLineTo(7.09f)
                curveToRelative(0f, -1.04f, 0.76f, -1.98f, 1.79f, -2.08f)
                curveTo(9.99f, 4.89f, 11f, 5.83f, 11f, 7f)
                verticalLineToRelative(9.86f)
                curveToRelative(0f, 2.13f, 1.61f, 3.99f, 3.74f, 4.13f)
                curveTo(17.07f, 21.14f, 19f, 19.3f, 19f, 17f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _Cable!!
    }

@Suppress("ObjectPropertyName")
private var _Cable: ImageVector? = null
