package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Traffic: ImageVector
    get() {
        if (_Traffic != null) {
            return _Traffic!!
        }
        _Traffic = ImageVector.Builder(
            name = "Traffic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8.86f)
                curveToRelative(1.72f, -0.45f, 3f, -2f, 3f, -3.86f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                curveToRelative(0f, 1.86f, 1.28f, 3.41f, 3f, 3.86f)
                verticalLineTo(10f)
                horizontalLineTo(4f)
                curveToRelative(0f, 1.86f, 1.28f, 3.41f, 3f, 3.86f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                curveToRelative(0f, 1.86f, 1.28f, 3.41f, 3f, 3.86f)
                verticalLineTo(21f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2.14f)
                curveToRelative(1.72f, -0.45f, 3f, -2f, 3f, -3.86f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-1.14f)
                curveToRelative(1.72f, -0.45f, 3f, -2f, 3f, -3.86f)
                close()
                moveToRelative(-8f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -0.001f, -3.999f)
                arcTo(2f, 2f, 0f, false, true, 12f, 19f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(2f, 2f, 0f, true, true, -0.001f, -3.999f)
                arcTo(2f, 2f, 0f, false, true, 12f, 14f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
        }.build()
        return _Traffic!!
    }

@Suppress("ObjectPropertyName")
private var _Traffic: ImageVector? = null
