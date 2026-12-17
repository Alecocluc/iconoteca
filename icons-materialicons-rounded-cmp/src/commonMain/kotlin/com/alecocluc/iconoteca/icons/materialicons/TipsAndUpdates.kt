package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TipsAndUpdates: ImageVector
    get() {
        if (_TipsAndUpdates != null) {
            return _TipsAndUpdates!!
        }
        _TipsAndUpdates = ImageVector.Builder(
            name = "TipsAndUpdates",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 20f)
                horizontalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(-2f, -2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(11.5f, -8.5f)
                curveToRelative(0f, 3.82f, -2.66f, 5.86f, -3.77f, 6.5f)
                horizontalLineTo(5.27f)
                curveToRelative(-1.11f, -0.64f, -3.77f, -2.68f, -3.77f, -6.5f)
                curveTo(1.5f, 5.36f, 4.86f, 2f, 9f, 2f)
                reflectiveCurveToRelative(7.5f, 3.36f, 7.5f, 7.5f)
                close()
                moveToRelative(4.87f, -2.13f)
                lineTo(20f, 8f)
                lineToRelative(1.37f, 0.63f)
                lineTo(22f, 10f)
                lineToRelative(0.63f, -1.37f)
                lineTo(24f, 8f)
                lineToRelative(-1.37f, -0.63f)
                lineTo(22f, 6f)
                lineToRelative(-0.63f, 1.37f)
                close()
                moveTo(19f, 6f)
                lineToRelative(0.94f, -2.06f)
                lineTo(22f, 3f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(19f, 0f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(16f, 3f)
                lineToRelative(2.06f, 0.94f)
                lineTo(19f, 6f)
                close()
            }
        }.build()
        return _TipsAndUpdates!!
    }

@Suppress("ObjectPropertyName")
private var _TipsAndUpdates: ImageVector? = null
