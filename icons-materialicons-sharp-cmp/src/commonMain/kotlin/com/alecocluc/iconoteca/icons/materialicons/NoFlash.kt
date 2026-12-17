package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoFlash: ImageVector
    get() {
        if (_NoFlash != null) {
            return _NoFlash!!
        }
        _NoFlash = ImageVector.Builder(
            name = "NoFlash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.45f, 2.45f)
                lineTo(1.04f, 3.87f)
                lineToRelative(5.3f, 5.3f)
                lineToRelative(-0.2f, 0.23f)
                horizontalLineTo(2f)
                verticalLineTo(22f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-1.17f)
                lineToRelative(2.13f, 2.13f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.45f, 2.45f)
                close()
                moveTo(10f, 20f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                curveToRelative(0f, -1.95f, 1.4f, -3.57f, 3.25f, -3.92f)
                lineToRelative(1.57f, 1.57f)
                curveToRelative(-0.26f, -0.09f, -0.53f, -0.15f, -0.82f, -0.15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                curveToRelative(0f, -0.29f, -0.06f, -0.56f, -0.15f, -0.82f)
                lineToRelative(1.57f, 1.57f)
                arcTo(3.993f, 3.993f, 0f, false, true, 10f, 20f)
                close()
                moveToRelative(8f, -4.83f)
                lineTo(10.83f, 8f)
                horizontalLineToRelative(1.75f)
                lineToRelative(1.28f, 1.4f)
                horizontalLineTo(18f)
                verticalLineToRelative(5.77f)
                close()
                moveToRelative(2.4f, -9.57f)
                horizontalLineTo(22f)
                lineTo(19f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                lineToRelative(-1.6f, 3.6f)
                close()
            }
        }.build()
        return _NoFlash!!
    }

@Suppress("ObjectPropertyName")
private var _NoFlash: ImageVector? = null
