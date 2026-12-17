package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HomeMini: ImageVector
    get() {
        if (_HomeMini != null) {
            return _HomeMini!!
        }
        _HomeMini = ImageVector.Builder(
            name = "HomeMini",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 7f)
                curveToRelative(-7.91f, 0f, -8f, 4.8f, -8f, 5f)
                horizontalLineToRelative(16f)
                curveToRelative(-0.01f, -0.49f, -0.36f, -5f, -8f, -5f)
                close()
                moveTo(9.14f, 17f)
                horizontalLineToRelative(5.72f)
                curveToRelative(2.1f, 0f, 3.92f, -1.24f, 4.71f, -3f)
                horizontalLineTo(4.42f)
                curveToRelative(0.8f, 1.76f, 2.62f, 3f, 4.72f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                curveTo(4.19f, 5f, 2f, 9.48f, 2f, 12f)
                curveToRelative(0f, 3.86f, 3.13f, 7f, 6.99f, 7f)
                horizontalLineToRelative(6.02f)
                curveTo(17.7f, 19f, 22f, 16.92f, 22f, 12f)
                curveToRelative(0f, 0f, 0f, -7f, -10f, -7f)
                close()
                moveToRelative(2.86f, 12f)
                horizontalLineTo(9.14f)
                curveToRelative(-2.1f, 0f, -3.92f, -1.24f, -4.71f, -3f)
                horizontalLineToRelative(15.15f)
                curveToRelative(-0.8f, 1.76f, -2.62f, 3f, -4.72f, 3f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -0.2f, 0.09f, -5f, 8f, -5f)
                curveToRelative(7.64f, 0f, 7.99f, 4.51f, 8f, 5f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _HomeMini!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMini: ImageVector? = null
