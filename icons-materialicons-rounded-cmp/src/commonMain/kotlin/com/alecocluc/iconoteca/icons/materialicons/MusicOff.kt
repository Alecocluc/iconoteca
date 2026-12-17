package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MusicOff: ImageVector
    get() {
        if (_MusicOff != null) {
            return _MusicOff!!
        }
        _MusicOff = ImageVector.Builder(
            name = "MusicOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9.61f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3.61f)
                lineToRelative(2f, 2f)
                close()
                moveTo(5.12f, 3.56f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(8.29f, 8.3f)
                verticalLineToRelative(0.28f)
                curveToRelative(-0.94f, -0.54f, -2.1f, -0.75f, -3.33f, -0.32f)
                curveToRelative(-1.34f, 0.48f, -2.37f, 1.67f, -2.61f, 3.07f)
                arcToRelative(4.007f, 4.007f, 0f, false, false, 4.59f, 4.65f)
                curveToRelative(1.96f, -0.31f, 3.35f, -2.11f, 3.35f, -4.1f)
                verticalLineToRelative(-1.58f)
                lineToRelative(5.02f, 5.02f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(5.12f, 3.56f)
                close()
            }
        }.build()
        return _MusicOff!!
    }

@Suppress("ObjectPropertyName")
private var _MusicOff: ImageVector? = null
