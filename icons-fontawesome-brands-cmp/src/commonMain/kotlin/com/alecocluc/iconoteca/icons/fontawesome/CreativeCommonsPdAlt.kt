package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsPdAlt: ImageVector
    get() {
        if (_CreativeCommonsPdAlt != null) {
            return _CreativeCommonsPdAlt!!
        }
        _CreativeCommonsPdAlt = ImageVector.Builder(
            name = "CreativeCommonsPdAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.6f, 8f)
                curveTo(112.7f, 8f, 8f, 123.1f, 8f, 256f)
                curveTo(8f, 394.5f, 121.6f, 504f, 255.6f, 504f)
                curveTo(385.5f, 504f, 504f, 403.1f, 504f, 256f)
                curveTo(504f, 118.1f, 397.4f, 8f, 255.6f, 8f)
                close()
                moveToRelative(0.8f, 450.8f)
                curveToRelative(-112.5f, 0f, -203.7f, -93f, -203.7f, -202.8f)
                curveToRelative(0f, -105.4f, 85.5f, -203.3f, 203.7f, -203.3f)
                curveToRelative(112.6f, 0f, 202.9f, 89.5f, 202.8f, 203.3f)
                curveToRelative(0f, 121.7f, -99.6f, 202.8f, -202.8f, 202.8f)
                close()
                moveTo(324.7f, 186f)
                lineToRelative(-53.2f, 0f)
                lineToRelative(0f, 137.2f)
                lineToRelative(53.2f, 0f)
                curveToRelative(21.4f, 0f, 70f, -5.1f, 70f, -68.6f)
                curveToRelative(0f, -63.4f, -48.6f, -68.6f, -70f, -68.6f)
                close()
                moveToRelative(0.8f, 108.5f)
                lineToRelative(-19.9f, 0f)
                lineToRelative(0f, -79.7f)
                lineToRelative(19.4f, -0.1f)
                curveToRelative(3.8f, 0f, 35f, -2.1f, 35f, 39.9f)
                curveToRelative(0f, 24.6f, -10.5f, 39.9f, -34.5f, 39.9f)
                close()
                moveTo(211.7f, 186f)
                lineToRelative(-68.2f, 0f)
                lineToRelative(0f, 137.3f)
                lineToRelative(34.6f, 0f)
                lineToRelative(0f, -44.3f)
                lineToRelative(27f, 0f)
                curveToRelative(54.1f, 0f, 57.1f, -37.5f, 57.1f, -46.5f)
                curveToRelative(0f, -31f, -16.8f, -46.5f, -50.5f, -46.5f)
                close()
                moveToRelative(-4.9f, 67.3f)
                lineToRelative(-29.2f, 0f)
                lineToRelative(0f, -41.6f)
                lineToRelative(28.3f, 0f)
                curveToRelative(30.9f, 0f, 28.8f, 41.6f, 0.9f, 41.6f)
                close()
            }
        }.build()
        return _CreativeCommonsPdAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsPdAlt: ImageVector? = null
