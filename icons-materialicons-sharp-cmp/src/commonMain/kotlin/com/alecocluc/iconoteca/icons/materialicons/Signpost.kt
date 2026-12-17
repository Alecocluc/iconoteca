package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Signpost: ImageVector
    get() {
        if (_Signpost != null) {
            return _Signpost!!
        }
        _Signpost = ImageVector.Builder(
            name = "Signpost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(6.62f)
                curveToRelative(-0.4f, 0f, -0.78f, 0.16f, -1.06f, 0.44f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.28f, 0.28f, 0.66f, 0.44f, 1.06f, 0.44f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.38f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.59f, -0.59f, 0.59f, -1.54f, 0f, -2.12f)
                lineToRelative(-1.5f, -1.5f)
                curveToRelative(-0.28f, -0.28f, -0.66f, -0.44f, -1.06f, -0.44f)
                horizontalLineTo(13f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
