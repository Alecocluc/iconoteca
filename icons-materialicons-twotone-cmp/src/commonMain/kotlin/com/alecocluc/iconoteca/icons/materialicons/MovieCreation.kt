package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MovieCreation: ImageVector
    get() {
        if (_MovieCreation != null) {
            return _MovieCreation!!
        }
        _MovieCreation = ImageVector.Builder(
            name = "MovieCreation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 6.47f)
                verticalLineTo(18f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                horizontalLineTo(5.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 4f)
                lineToRelative(2f, 4f)
                horizontalLineToRelative(-3f)
                lineToRelative(-2f, -4f)
                horizontalLineToRelative(-2f)
                lineToRelative(2f, 4f)
                horizontalLineToRelative(-3f)
                lineToRelative(-2f, -4f)
                horizontalLineTo(8f)
                lineToRelative(2f, 4f)
                horizontalLineTo(7f)
                lineTo(5f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(6.47f)
                lineTo(5.76f, 10f)
                horizontalLineTo(20f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _MovieCreation!!
    }

@Suppress("ObjectPropertyName")
private var _MovieCreation: ImageVector? = null
