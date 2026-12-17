package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Polygon: ImageVector
    get() {
        if (_Polygon != null) {
            return _Polygon!!
        }
        _Polygon = ImageVector.Builder(
            name = "Polygon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.81f, 52.19f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(27.84f, 27.84f, 0f, false, false, -5.88f, 8.65f)
                lineToRelative(-34.56f, -9.42f)
                arcTo(28f, 28f, 0f, false, false, 100.2f, 28.19f)
                horizontalLineToRelative(0f)
                arcToRelative(28.05f, 28.05f, 0f, false, false, -3.48f, 35.37f)
                lineTo(57.91f, 98.49f)
                arcToRelative(28f, 28f, 0f, false, false, -37.72f, 1.71f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 39.6f)
                lineToRelative(0.18f, -0.19f)
                lineToRelative(75.32f, 55.24f)
                arcTo(28f, 28f, 0f, true, false, 173f, 183.2f)
                lineToRelative(29.56f, -83.75f)
                arcTo(28.52f, 28.52f, 0f, false, false, 208f, 100f)
                arcToRelative(28f, 28f, 0f, false, false, 19.8f, -47.79f)
                close()
                moveTo(105.86f, 33.85f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 28.29f)
                arcTo(20f, 20f, 0f, false, true, 105.86f, 33.85f)
                close()
                moveToRelative(-80f, 100.29f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 0f)
                arcTo(20f, 20f, 0f, false, true, 25.85f, 134.14f)
                close()
                moveToRelative(148.3f, 88f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.28f)
                arcTo(20f, 20f, 0f, false, true, 174.15f, 222.15f)
                close()
                moveToRelative(-8.7f, -41.6f)
                arcToRelative(28f, 28f, 0f, false, false, -25.25f, 7.66f)
                horizontalLineToRelative(0f)
                lineToRelative(-0.18f, 0.19f)
                lineTo(64.71f, 133.16f)
                arcToRelative(28.13f, 28.13f, 0f, false, false, -1.44f, -28.73f)
                lineTo(102.08f, 69.5f)
                arcToRelative(28f, 28f, 0f, false, false, 43.6f, -10.36f)
                lineToRelative(34.56f, 9.43f)
                arcToRelative(28f, 28f, 0f, false, false, 8f, 23.22f)
                arcToRelative(27.64f, 27.64f, 0f, false, false, 6.8f, 5f)
                close()
                moveToRelative(56.7f, -94.41f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.29f)
                arcTo(20f, 20f, 0f, false, true, 222.15f, 86.14f)
                close()
            }
        }.build()
        return _Polygon!!
    }

@Suppress("ObjectPropertyName")
private var _Polygon: ImageVector? = null
