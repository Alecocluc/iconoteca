package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CellWifi: ImageVector
    get() {
        if (_CellWifi != null) {
            return _CellWifi!!
        }
        _CellWifi = ImageVector.Builder(
            name = "CellWifi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.29f, 7.68f)
                lineTo(7.7f, 20.29f)
                curveToRelative(-0.63f, 0.63f, -0.18f, 1.71f, 0.71f, 1.71f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(8.39f)
                curveToRelative(0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-7.22f)
                lineToRelative(2f, -2f)
                verticalLineTo(20f)
                close()
                moveTo(9.61f, 10.68f)
                curveToRelative(-0.28f, 0.17f, -0.32f, 0.56f, -0.09f, 0.79f)
                lineToRelative(0.82f, 0.82f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(0.82f, -0.82f)
                curveToRelative(0.23f, -0.23f, 0.18f, -0.62f, -0.09f, -0.79f)
                curveToRelative(-0.87f, -0.54f, -1.99f, -0.54f, -2.87f, 0f)
                close()
                moveTo(8.42f, 9.3f)
                arcToRelative(4.553f, 4.553f, 0f, false, true, 5.27f, 0f)
                curveToRelative(0.36f, 0.26f, 0.85f, 0.22f, 1.16f, -0.1f)
                curveToRelative(0.39f, -0.39f, 0.35f, -1.06f, -0.1f, -1.38f)
                arcToRelative(6.402f, 6.402f, 0f, false, false, -7.4f, 0f)
                curveToRelative(-0.45f, 0.32f, -0.5f, 0.99f, -0.1f, 1.38f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.17f, 0.1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.26f, 6.69f)
                curveToRelative(0.34f, 0.28f, 0.83f, 0.28f, 1.14f, -0.03f)
                lineToRelative(0.12f, -0.12f)
                curveToRelative(0.35f, -0.35f, 0.31f, -0.92f, -0.08f, -1.24f)
                curveToRelative(-3.67f, -3.05f, -9.02f, -3.07f, -12.7f, -0.06f)
                curveToRelative(-0.43f, 0.35f, -0.47f, 0.99f, -0.08f, 1.37f)
                curveToRelative(0.32f, 0.33f, 0.84f, 0.37f, 1.19f, 0.08f)
                curveToRelative(3.01f, -2.48f, 7.4f, -2.48f, 10.41f, 0f)
                close()
            }
        }.build()
        return _CellWifi!!
    }

@Suppress("ObjectPropertyName")
private var _CellWifi: ImageVector? = null
