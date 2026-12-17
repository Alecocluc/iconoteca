package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FilePresent: ImageVector
    get() {
        if (_FilePresent != null) {
            return _FilePresent!!
        }
        _FilePresent = ImageVector.Builder(
            name = "FilePresent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.17f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8.83f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineToRelative(-4.83f, -4.83f)
                curveToRelative(-0.37f, -0.38f, -0.88f, -0.59f, -1.41f, -0.59f)
                close()
                moveTo(16f, 15f)
                curveToRelative(0f, 2.34f, -2.01f, 4.21f, -4.39f, 3.98f)
                curveTo(9.53f, 18.78f, 8f, 16.92f, 8f, 14.83f)
                verticalLineTo(9.64f)
                curveToRelative(0f, -1.31f, 0.94f, -2.5f, 2.24f, -2.63f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 9.5f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(5.39f)
                curveToRelative(0f, 1f, 0.68f, 1.92f, 1.66f, 2.08f)
                arcTo(2f, 2f, 0f, false, false, 14f, 15f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-2f, -8f)
                verticalLineTo(4f)
                lineToRelative(4f, 4f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                close()
            }
        }.build()
        return _FilePresent!!
    }

@Suppress("ObjectPropertyName")
private var _FilePresent: ImageVector? = null
