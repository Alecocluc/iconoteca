package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MovieFilter: ImageVector
    get() {
        if (_MovieFilter != null) {
            return _MovieFilter!!
        }
        _MovieFilter = ImageVector.Builder(
            name = "MovieFilter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 4f)
                horizontalLineTo(18f)
                lineToRelative(1.74f, 2.61f)
                curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.33f, 0f, -0.65f, -0.17f, -0.83f, -0.45f)
                lineTo(15f, 4f)
                horizontalLineToRelative(-2f)
                lineToRelative(1.74f, 2.61f)
                curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.33f, 0f, -0.65f, -0.17f, -0.83f, -0.45f)
                lineTo(10f, 4f)
                horizontalLineTo(8f)
                lineToRelative(1.74f, 2.61f)
                curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.33f, 0f, -0.64f, -0.17f, -0.83f, -0.45f)
                lineTo(5f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                close()
                moveTo(11.25f, 15.25f)
                lineTo(10f, 18f)
                lineToRelative(-1.25f, -2.75f)
                lineTo(6f, 14f)
                lineToRelative(2.75f, -1.25f)
                lineTo(10f, 10f)
                lineToRelative(1.25f, 2.75f)
                lineTo(14f, 14f)
                lineToRelative(-2.75f, 1.25f)
                close()
                moveToRelative(5.69f, -3.31f)
                lineTo(16f, 14f)
                lineToRelative(-0.94f, -2.06f)
                lineTo(13f, 11f)
                lineToRelative(2.06f, -0.94f)
                lineTo(16f, 8f)
                lineToRelative(0.94f, 2.06f)
                lineTo(19f, 11f)
                lineToRelative(-2.06f, 0.94f)
                close()
            }
        }.build()
        return _MovieFilter!!
    }

@Suppress("ObjectPropertyName")
private var _MovieFilter: ImageVector? = null
