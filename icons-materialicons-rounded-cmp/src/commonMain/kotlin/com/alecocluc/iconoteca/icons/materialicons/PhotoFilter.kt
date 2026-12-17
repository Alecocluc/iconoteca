package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PhotoFilter: ImageVector
    get() {
        if (_PhotoFilter != null) {
            return _PhotoFilter!!
        }
        _PhotoFilter = ImageVector.Builder(
            name = "PhotoFilter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.02f, 10.99f)
                verticalLineTo(18f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(7f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(5.02f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-8.01f)
                curveToRelative(0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f)
                reflectiveCurveToRelative(-0.99f, 0.44f, -0.99f, 0.99f)
                close()
                moveToRelative(-5.77f, -0.24f)
                lineTo(12.46f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-0.79f, 1.75f)
                lineToRelative(-1.76f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.75f, 0.79f)
                lineToRelative(0.79f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.79f, -1.75f)
                lineToRelative(1.76f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.75f, -0.8f)
                close()
                moveToRelative(4.69f, -4.69f)
                lineToRelative(-0.6f, -1.32f)
                curveToRelative(-0.13f, -0.29f, -0.55f, -0.29f, -0.69f, 0f)
                lineToRelative(-0.6f, 1.32f)
                lineToRelative(-1.32f, 0.6f)
                curveToRelative(-0.29f, 0.13f, -0.29f, 0.55f, 0f, 0.69f)
                lineToRelative(1.32f, 0.6f)
                lineToRelative(0.6f, 1.32f)
                curveToRelative(0.13f, 0.29f, 0.55f, 0.29f, 0.69f, 0f)
                lineToRelative(0.6f, -1.32f)
                lineToRelative(1.32f, -0.6f)
                curveToRelative(0.29f, -0.13f, 0.29f, -0.55f, 0f, -0.69f)
                lineToRelative(-1.32f, -0.6f)
                close()
            }
        }.build()
        return _PhotoFilter!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter: ImageVector? = null
