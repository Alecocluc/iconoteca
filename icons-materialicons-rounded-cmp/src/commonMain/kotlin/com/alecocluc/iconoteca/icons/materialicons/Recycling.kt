package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Recycling: ImageVector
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
                moveTo(6.2f, 7.41f)
                arcToRelative(0.501f, 0.501f, 0f, false, true, -0.17f, -0.68f)
                lineTo(7.2f, 4.78f)
                lineToRelative(1.03f, -1.71f)
                curveToRelative(0.39f, -0.65f, 1.33f, -0.65f, 1.72f, 0f)
                lineToRelative(1.48f, 2.46f)
                lineToRelative(-1.23f, 2.06f)
                lineToRelative(-0.72f, 1.2f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.71f, 0.17f)
                lineTo(6.2f, 7.41f)
                close()
                moveToRelative(15.52f, 5.56f)
                lineToRelative(-1.34f, -2.24f)
                arcToRelative(0.512f, 0.512f, 0f, false, false, -0.68f, -0.18f)
                lineToRelative(-2.6f, 1.5f)
                curveToRelative(-0.24f, 0.14f, -0.32f, 0.45f, -0.18f, 0.69f)
                lineTo(18.87f, 16f)
                horizontalLineToRelative(1.09f)
                curveToRelative(0.61f, 0f, 1.2f, -0.26f, 1.59f, -0.73f)
                curveToRelative(0.3f, -0.37f, 0.45f, -0.82f, 0.45f, -1.27f)
                curveToRelative(0f, -0.36f, -0.1f, -0.71f, -0.28f, -1.03f)
                close()
                moveTo(16f, 21f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2f, 2f, 0f, false, false, 1.79f, -1.11f)
                lineTo(20.74f, 17f)
                horizontalLineTo(16f)
                verticalLineToRelative(-0.79f)
                curveToRelative(0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f)
                lineToRelative(-2.79f, 2.79f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, -0.35f)
                verticalLineTo(21f)
                close()
                moveToRelative(-6.5f, -4f)
                horizontalLineTo(5.7f)
                lineToRelative(-0.84f, 1.41f)
                curveToRelative(-0.3f, 0.5f, -0.32f, 1.12f, -0.06f, 1.65f)
                curveToRelative(0.28f, 0.57f, 0.87f, 0.94f, 1.52f, 0.94f)
                horizontalLineTo(9.5f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                close()
                moveToRelative(-3.38f, -2.65f)
                lineToRelative(0.7f, 0.42f)
                curveToRelative(0.38f, 0.23f, 0.85f, -0.12f, 0.74f, -0.55f)
                lineToRelative(-0.96f, -3.84f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.6f, -0.36f)
                lineToRelative(-3.83f, 0.96f)
                curveToRelative(-0.43f, 0.11f, -0.52f, 0.68f, -0.14f, 0.91f)
                lineToRelative(0.66f, 0.4f)
                lineToRelative(-0.41f, 0.69f)
                curveToRelative(-0.35f, 0.59f, -0.38f, 1.31f, -0.07f, 1.92f)
                lineToRelative(1.63f, 3.26f)
                lineToRelative(2.28f, -3.81f)
                close()
                moveToRelative(10.9f, -9.21f)
                lineToRelative(-1.3f, -2.17f)
                curveTo(15.35f, 2.37f, 14.7f, 2f, 14f, 2f)
                horizontalLineToRelative(-3.53f)
                lineToRelative(3.12f, 5.2f)
                lineToRelative(-0.69f, 0.41f)
                curveToRelative(-0.38f, 0.23f, -0.3f, 0.81f, 0.14f, 0.91f)
                lineToRelative(3.83f, 0.96f)
                curveToRelative(0.27f, 0.07f, 0.54f, -0.1f, 0.61f, -0.36f)
                lineToRelative(0.96f, -3.83f)
                arcToRelative(0.499f, 0.499f, 0f, false, false, -0.74f, -0.55f)
                lineToRelative(-0.68f, 0.4f)
                close()
            }
        }.build()
        return _Recycling!!
    }

@Suppress("ObjectPropertyName")
private var _Recycling: ImageVector? = null
