package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Wind: ImageVector
    get() {
        if (_Wind != null) {
            return _Wind!!
        }
        _Wind = ImageVector.Builder(
            name = "Wind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 184f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                curveToRelative(-12.9f, 0f, -25.36f, -8.38f, -29.63f, -19.92f)
                arcToRelative(6f, 6f, 0f, false, true, 11.26f, -4.16f)
                curveTo(136.13f, 196.69f, 144.2f, 202f, 152f, 202f)
                arcToRelative(18f, 18f, 0f, false, false, 0f, -36f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(152f)
                arcTo(30f, 30f, 0f, false, true, 182f, 184f)
                close()
                moveTo(150f, 72f)
                arcToRelative(30f, 30f, 0f, false, false, -30f, -30f)
                curveToRelative(-12.9f, 0f, -25.36f, 8.38f, -29.63f, 19.92f)
                arcToRelative(6f, 6f, 0f, true, false, 11.26f, 4.16f)
                curveTo(104.13f, 59.31f, 112.2f, 54f, 120f, 54f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcTo(30f, 30f, 0f, false, false, 150f, 72f)
                close()
                moveToRelative(58f, 2f)
                curveToRelative(-12.9f, 0f, -25.36f, 8.38f, -29.63f, 19.92f)
                arcToRelative(6f, 6f, 0f, true, false, 11.26f, 4.16f)
                curveTo(192.13f, 91.31f, 200.2f, 86f, 208f, 86f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(208f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -60f)
                close()
            }
        }.build()
        return _Wind!!
    }

@Suppress("ObjectPropertyName")
private var _Wind: ImageVector? = null
