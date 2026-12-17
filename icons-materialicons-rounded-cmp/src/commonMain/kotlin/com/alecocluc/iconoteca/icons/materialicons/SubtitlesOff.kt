package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SubtitlesOff: ImageVector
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
                lineToRelative(8f, 8f)
                horizontalLineTo(19f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-2.17f)
                lineToRelative(4.93f, 4.93f)
                curveToRelative(0.15f, -0.28f, 0.24f, -0.59f, 0.24f, -0.93f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                lineToRelative(-6f, -6f)
                lineToRelative(-1.71f, -1.71f)
                lineTo(12f, 12f)
                lineTo(3.16f, 3.16f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.49f, 0.49f)
                curveToRelative(-0.15f, 0.29f, -0.24f, 0.6f, -0.24f, 0.94f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(2.25f, 2.25f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(20f, 20f)
                close()
                moveTo(8f, 13f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(6f, 4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(8f)
                curveToRelative(0.08f, 0f, 0.14f, 0.03f, 0.21f, 0.04f)
                lineToRelative(0.74f, 0.74f)
                curveToRelative(0.02f, 0.08f, 0.05f, 0.14f, 0.05f, 0.22f)
                close()
            }
        }.build()
        return _SubtitlesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SubtitlesOff: ImageVector? = null
