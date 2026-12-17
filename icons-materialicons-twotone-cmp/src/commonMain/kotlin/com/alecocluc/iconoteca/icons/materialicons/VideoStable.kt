package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VideoStable: ImageVector
    get() {
        if (_VideoStable != null) {
            return _VideoStable!!
        }
        _VideoStable = ImageVector.Builder(
            name = "VideoStable",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(7.063f, 13.319f)
                lineToRelative(1.32f, -4.926f)
                lineToRelative(8.558f, 2.293f)
                lineToRelative(-1.32f, 4.926f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(4f, 18f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.95f)
                lineToRelative(-2.33f, 8.73f)
                lineTo(16.82f, 18f)
                horizontalLineTo(4f)
                close()
                moveToRelative(11.62f, -2.39f)
                lineToRelative(-8.55f, -2.29f)
                lineTo(8.38f, 8.4f)
                lineToRelative(8.56f, 2.29f)
                lineToRelative(-1.32f, 4.92f)
                close()
                moveTo(20f, 18f)
                horizontalLineToRelative(-2.95f)
                lineToRelative(2.34f, -8.73f)
                lineTo(7.18f, 6f)
                horizontalLineTo(20f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _VideoStable!!
    }

@Suppress("ObjectPropertyName")
private var _VideoStable: ImageVector? = null
