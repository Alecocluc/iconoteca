package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SubtitlesOff: ImageVector
    get() {
        if (_SubtitlesOff != null) {
            return _SubtitlesOff!!
        }
        _SubtitlesOff = ImageVector.Builder(
            name = "SubtitlesOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(6.83f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(11.17f)
                lineToRelative(1.76f, 1.76f)
                curveToRelative(0.15f, -0.28f, 0.24f, -0.59f, 0.24f, -0.93f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                horizontalLineToRelative(-5.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(18f)
                close()
                moveTo(1.04f, 3.87f)
                lineToRelative(1.2f, 1.2f)
                curveTo(2.09f, 5.35f, 2f, 5.66f, 2f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(2.96f, 2.96f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.45f, 2.45f)
                lineTo(1.04f, 3.87f)
                close()
                moveTo(4f, 6.83f)
                lineTo(7.17f, 10f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.17f)
                lineTo(11.17f, 14f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(4f)
                verticalLineTo(6.83f)
                close()
            }
        }.build()
        return _SubtitlesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SubtitlesOff: ImageVector? = null
