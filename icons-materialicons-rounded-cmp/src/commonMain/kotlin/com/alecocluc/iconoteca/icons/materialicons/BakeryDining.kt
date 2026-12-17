package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BakeryDining: ImageVector
    get() {
        if (_BakeryDining != null) {
            return _BakeryDining!!
        }
        _BakeryDining = ImageVector.Builder(
            name = "BakeryDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.77f, 8.55f)
                lineToRelative(-1.17f, -0.47f)
                curveToRelative(-0.62f, -0.25f, -1.31f, 0.17f, -1.37f, 0.84f)
                lineTo(15.49f, 17f)
                horizontalLineTo(17f)
                lineToRelative(2.6f, -6.5f)
                curveToRelative(0.31f, -0.77f, -0.06f, -1.65f, -0.83f, -1.95f)
                close()
                moveTo(6.4f, 8.08f)
                lineToRelative(-1.17f, 0.47f)
                curveToRelative(-0.77f, 0.3f, -1.14f, 1.18f, -0.83f, 1.95f)
                lineTo(7f, 17f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-0.74f, -8.08f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -1.36f, -0.84f)
                close()
                moveTo(13.36f, 6f)
                horizontalLineToRelative(-2.71f)
                curveToRelative(-0.89f, 0f, -1.58f, 0.76f, -1.5f, 1.64f)
                lineToRelative(0.85f, 9.35f)
                horizontalLineToRelative(4f)
                lineToRelative(0.85f, -9.36f)
                curveToRelative(0.08f, -0.87f, -0.61f, -1.63f, -1.49f, -1.63f)
                close()
                moveTo(3.18f, 13.72f)
                lineToRelative(-1f, 1.93f)
                curveToRelative(-0.19f, 0.36f, -0.23f, 0.78f, -0.12f, 1.19f)
                curveToRelative(0.29f, 1.01f, 1.43f, 1.41f, 2.38f, 0.94f)
                lineToRelative(1.05f, -0.52f)
                lineToRelative(-1.4f, -3.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, -0.05f)
                close()
                moveToRelative(18.64f, 1.93f)
                lineToRelative(-1f, -1.93f)
                arcToRelative(0.503f, 0.503f, 0f, false, false, -0.91f, 0.04f)
                lineToRelative(-1.4f, 3.49f)
                lineToRelative(1.05f, 0.52f)
                curveToRelative(0.94f, 0.47f, 2.09f, 0.07f, 2.38f, -0.94f)
                curveToRelative(0.11f, -0.4f, 0.07f, -0.82f, -0.12f, -1.18f)
                close()
            }
        }.build()
        return _BakeryDining!!
    }

@Suppress("ObjectPropertyName")
private var _BakeryDining: ImageVector? = null
