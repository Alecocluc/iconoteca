package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Recycling: ImageVector
    get() {
        if (_Recycling != null) {
            return _Recycling!!
        }
        _Recycling = ImageVector.Builder(
            name = "Recycling",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.77f, 7.15f)
                lineTo(7.2f, 4.78f)
                lineToRelative(1.03f, -1.71f)
                curveToRelative(0.39f, -0.65f, 1.33f, -0.65f, 1.72f, 0f)
                lineToRelative(1.48f, 2.46f)
                lineToRelative(-1.23f, 2.06f)
                lineToRelative(-1f, 1.62f)
                lineToRelative(-3.43f, -2.06f)
                close()
                moveToRelative(15.95f, 5.82f)
                lineToRelative(-1.6f, -2.66f)
                lineToRelative(-3.46f, 2f)
                lineTo(18.87f, 16f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                curveToRelative(0f, -0.36f, -0.1f, -0.71f, -0.28f, -1.03f)
                close()
                moveTo(16f, 21f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2f, 2f, 0f, false, false, 1.79f, -1.11f)
                lineTo(20.74f, 17f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-6f, -4f)
                horizontalLineTo(5.7f)
                lineToRelative(-0.84f, 1.41f)
                curveToRelative(-0.3f, 0.5f, -0.32f, 1.12f, -0.06f, 1.65f)
                curveToRelative(0.28f, 0.57f, 0.87f, 0.94f, 1.52f, 0.94f)
                horizontalLineTo(10f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-3.88f, -2.65f)
                lineToRelative(1.73f, 1.04f)
                lineTo(6.48f, 9.9f)
                lineTo(1f, 11.27f)
                lineToRelative(1.7f, 1.02f)
                lineToRelative(-0.41f, 0.69f)
                curveToRelative(-0.35f, 0.59f, -0.38f, 1.31f, -0.07f, 1.92f)
                lineToRelative(1.63f, 3.26f)
                lineToRelative(2.27f, -3.81f)
                close()
                moveToRelative(10.9f, -9.21f)
                lineToRelative(-1.3f, -2.17f)
                curveTo(15.35f, 2.37f, 14.7f, 2f, 14f, 2f)
                horizontalLineToRelative(-3.53f)
                lineToRelative(3.12f, 5.2f)
                lineToRelative(-1.72f, 1.03f)
                lineToRelative(5.49f, 1.37f)
                lineToRelative(1.37f, -5.49f)
                lineToRelative(-1.71f, 1.03f)
                close()
            }
        }.build()
        return _Recycling!!
    }

@Suppress("ObjectPropertyName")
private var _Recycling: ImageVector? = null
