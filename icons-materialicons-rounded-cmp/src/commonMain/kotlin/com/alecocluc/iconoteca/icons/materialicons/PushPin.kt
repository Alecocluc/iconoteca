package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PushPin: ImageVector
    get() {
        if (_PushPin != null) {
            return _PushPin!!
        }
        _PushPin = ImageVector.Builder(
            name = "PushPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12.87f)
                curveToRelative(0f, -0.47f, -0.34f, -0.85f, -0.8f, -0.98f)
                arcTo(2.997f, 2.997f, 0f, false, true, 16f, 9f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.38f, -0.93f, 2.54f, -2.2f, 2.89f)
                curveToRelative(-0.46f, 0.13f, -0.8f, 0.51f, -0.8f, 0.98f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4.98f)
                lineToRelative(0.02f, 7f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                lineToRelative(-0.02f, -7f)
                horizontalLineTo(18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.13f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
