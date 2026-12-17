package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Rtt: ImageVector
    get() {
        if (_Rtt != null) {
            return _Rtt!!
        }
        _Rtt = ImageVector.Builder(
            name = "Rtt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.76f, 4.69f)
                lineToRelative(-0.61f, 3.89f)
                curveToRelative(-0.12f, 0.78f, 0.48f, 1.49f, 1.28f, 1.49f)
                curveToRelative(0.64f, 0f, 1.18f, -0.46f, 1.28f, -1.09f)
                lineToRelative(0.53f, -3.41f)
                horizontalLineToRelative(2.58f)
                lineTo(11.8f, 18.43f)
                horizontalLineToRelative(-1.24f)
                curveToRelative(-0.63f, 0f, -1.16f, 0.46f, -1.26f, 1.08f)
                verticalLineToRelative(0.01f)
                curveToRelative(-0.13f, 0.78f, 0.47f, 1.48f, 1.26f, 1.48f)
                horizontalLineToRelative(4.67f)
                curveToRelative(0.63f, 0f, 1.17f, -0.46f, 1.26f, -1.08f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1.28f, 1.28f, 0f, false, false, -1.26f, -1.48f)
                horizontalLineToRelative(-0.86f)
                lineToRelative(2f, -12.86f)
                horizontalLineToRelative(2.58f)
                lineToRelative(-0.47f, 3.01f)
                curveToRelative(-0.12f, 0.78f, 0.48f, 1.49f, 1.28f, 1.49f)
                horizontalLineToRelative(0.03f)
                curveToRelative(0.64f, 0f, 1.18f, -0.46f, 1.28f, -1.09f)
                lineToRelative(0.57f, -3.67f)
                arcTo(2f, 2f, 0f, false, false, 19.66f, 3f)
                horizontalLineToRelative(-8.92f)
                curveToRelative(-0.98f, 0f, -1.82f, 0.72f, -1.98f, 1.69f)
                close()
                moveTo(8f, 5f)
                horizontalLineTo(4.86f)
                curveToRelative(-0.5f, 0f, -0.92f, 0.36f, -0.99f, 0.85f)
                curveToRelative(-0.1f, 0.6f, 0.37f, 1.15f, 0.99f, 1.15f)
                horizontalLineToRelative(2.83f)
                lineTo(8f, 5f)
                close()
                moveToRelative(-0.61f, 4f)
                horizontalLineTo(4.25f)
                curveToRelative(-0.5f, 0f, -0.92f, 0.36f, -0.99f, 0.85f)
                curveToRelative(-0.1f, 0.6f, 0.37f, 1.15f, 0.99f, 1.15f)
                horizontalLineToRelative(2.83f)
                lineToRelative(0.31f, -2f)
                close()
                moveToRelative(0.92f, 8f)
                horizontalLineTo(3.17f)
                curveToRelative(-0.49f, 0f, -0.91f, 0.36f, -0.99f, 0.85f)
                curveToRelative(-0.1f, 0.6f, 0.37f, 1.15f, 0.99f, 1.15f)
                horizontalLineTo(8f)
                lineToRelative(0.31f, -2f)
                close()
                moveToRelative(0.62f, -4f)
                horizontalLineTo(3.79f)
                curveToRelative(-0.49f, 0f, -0.91f, 0.36f, -0.99f, 0.85f)
                curveToRelative(-0.1f, 0.6f, 0.37f, 1.15f, 0.99f, 1.15f)
                horizontalLineToRelative(4.84f)
                lineToRelative(0.3f, -2f)
                close()
            }
        }.build()
        return _Rtt!!
    }

@Suppress("ObjectPropertyName")
private var _Rtt: ImageVector? = null
