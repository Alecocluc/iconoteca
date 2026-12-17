package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PhotoFilter: ImageVector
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
                moveTo(19f, 10f)
                verticalLineToRelative(9f)
                horizontalLineTo(4.98f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-2.94f, -2.06f)
                lineTo(17f, 10f)
                lineToRelative(0.94f, -2.06f)
                lineTo(20f, 7f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(17f, 4f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(14f, 7f)
                close()
                moveTo(12f, 8f)
                lineToRelative(-1.25f, 2.75f)
                lineTo(8f, 12f)
                lineToRelative(2.75f, 1.25f)
                lineTo(12f, 16f)
                lineToRelative(1.25f, -2.75f)
                lineTo(16f, 12f)
                lineToRelative(-2.75f, -1.25f)
                close()
            }
        }.build()
        return _PhotoFilter!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter: ImageVector? = null
