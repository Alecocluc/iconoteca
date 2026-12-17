package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoFlash: ImageVector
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
                moveTo(3.16f, 3.16f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.6f, 4.6f)
                lineToRelative(-0.21f, 0.23f)
                horizontalLineTo(3.6f)
                curveToRelative(-0.88f, 0f, -1.6f, 0.72f, -1.6f, 1.6f)
                verticalLineToRelative(9.4f)
                curveToRelative(0f, 0.88f, 0.72f, 1.6f, 1.6f, 1.6f)
                horizontalLineToRelative(12.8f)
                curveToRelative(0.75f, 0f, 1.38f, -0.52f, 1.55f, -1.22f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.16f, 3.16f)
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
                horizontalLineToRelative(0.87f)
                curveToRelative(0.56f, 0f, 1.1f, 0.24f, 1.48f, 0.65f)
                lineToRelative(0.69f, 0.75f)
                horizontalLineToRelative(2.54f)
                curveToRelative(0.88f, 0f, 1.6f, 0.72f, 1.6f, 1.6f)
                verticalLineToRelative(4.17f)
                close()
                moveToRelative(2.4f, -9.57f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.38f, 0f, 0.62f, 0.41f, 0.44f, 0.74f)
                lineTo(19f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.73f)
                curveToRelative(0.36f, 0f, 0.6f, 0.37f, 0.46f, 0.7f)
                lineTo(20.4f, 5.6f)
                close()
            }
        }.build()
        return _NoFlash!!
    }

@Suppress("ObjectPropertyName")
private var _NoFlash: ImageVector? = null
