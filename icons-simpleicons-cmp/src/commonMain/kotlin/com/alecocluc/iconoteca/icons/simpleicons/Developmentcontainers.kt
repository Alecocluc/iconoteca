package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Developmentcontainers: ImageVector
    get() {
        if (_Developmentcontainers != null) {
            return _Developmentcontainers!!
        }
        _Developmentcontainers = ImageVector.Builder(
            name = "Developmentcontainers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.31f, 0.615f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.382f, 0f)
                lineToRelative(8.998f, 3.648f)
                arcTo(2.1f, 2.1f, 0f, false, true, 24f, 6.208f)
                verticalLineToRelative(11.584f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -1.311f, 1.946f)
                lineToRelative(-8.998f, 3.648f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.382f, 0f)
                lineToRelative(-8.998f, -3.648f)
                arcTo(2.1f, 2.1f, 0f, false, true, 0f, 17.792f)
                verticalLineTo(6.208f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 1.311f, -1.946f)
                close()
                moveToRelative(2.705f, 1.668f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, -2.028f, 0f)
                lineToRelative(-9f, 3.647f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.187f, 0.278f)
                verticalLineToRelative(11.584f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.187f, 0.278f)
                lineToRelative(8.999f, 3.648f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, 2.028f, 0f)
                lineToRelative(8.999f, -3.648f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.187f, -0.278f)
                verticalLineTo(6.208f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.187f, -0.278f)
                close()
                moveTo(6.019f, 6.658f)
                lineTo(12f, 8.928f)
                lineToRelative(5.98f, -2.27f)
                curveToRelative(1.122f, -0.427f, 1.762f, 1.256f, 0.64f, 1.683f)
                lineToRelative(-5.72f, 2.17f)
                verticalLineTo(17.1f)
                curveToRelative(0f, 1.2f, -1.8f, 1.2f, -1.8f, 0f)
                verticalLineToRelative(-6.59f)
                lineTo(5.38f, 8.34f)
                curveToRelative(-1.122f, -0.426f, -0.482f, -2.109f, 0.64f, -1.683f)
            }
        }.build()
        return _Developmentcontainers!!
    }

@Suppress("ObjectPropertyName")
private var _Developmentcontainers: ImageVector? = null
