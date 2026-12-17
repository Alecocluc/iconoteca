package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OnlinePrediction: ImageVector
    get() {
        if (_OnlinePrediction != null) {
            return _OnlinePrediction!!
        }
        _OnlinePrediction = ImageVector.Builder(
            name = "OnlinePrediction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 11.5f)
                curveToRelative(0f, 2f, -2.5f, 3.5f, -2.5f, 5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -1.5f, -2.5f, -3f, -2.5f, -5f)
                curveTo(8.5f, 9.57f, 10.07f, 8f, 12f, 8f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                close()
                moveToRelative(-2.5f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(9f, -5.5f)
                curveToRelative(0f, -2.76f, -1.12f, -5.26f, -2.93f, -7.07f)
                lineToRelative(-1.06f, 1.06f)
                arcTo(8.481f, 8.481f, 0f, false, true, 20.5f, 12f)
                curveToRelative(0f, 2.34f, -0.95f, 4.47f, -2.49f, 6.01f)
                lineToRelative(1.06f, 1.06f)
                arcTo(9.969f, 9.969f, 0f, false, false, 22f, 12f)
                close()
                moveTo(3.5f, 12f)
                curveToRelative(0f, -2.34f, 0.95f, -4.47f, 2.49f, -6.01f)
                lineTo(4.93f, 4.93f)
                arcTo(9.969f, 9.969f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 2.76f, 1.12f, 5.26f, 2.93f, 7.07f)
                lineToRelative(1.06f, -1.06f)
                arcTo(8.481f, 8.481f, 0f, false, true, 3.5f, 12f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(0f, 1.52f, -0.62f, 2.89f, -1.61f, 3.89f)
                lineToRelative(1.06f, 1.06f)
                arcTo(6.976f, 6.976f, 0f, false, false, 19f, 12f)
                curveToRelative(0f, -1.93f, -0.78f, -3.68f, -2.05f, -4.95f)
                lineToRelative(-1.06f, 1.06f)
                curveToRelative(0.99f, 1f, 1.61f, 2.37f, 1.61f, 3.89f)
                close()
                moveTo(7.05f, 16.95f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(-1f, -1f, -1.61f, -2.37f, -1.61f, -3.89f)
                reflectiveCurveToRelative(0.62f, -2.89f, 1.61f, -3.89f)
                lineTo(7.05f, 7.05f)
                arcTo(6.976f, 6.976f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 1.93f, 0.78f, 3.68f, 2.05f, 4.95f)
                close()
            }
        }.build()
        return _OnlinePrediction!!
    }

@Suppress("ObjectPropertyName")
private var _OnlinePrediction: ImageVector? = null
