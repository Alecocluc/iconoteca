package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DownhillSkiing: ImageVector
    get() {
        if (_DownhillSkiing != null) {
            return _DownhillSkiing!!
        }
        _DownhillSkiing = ImageVector.Builder(
            name = "DownhillSkiing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 4.5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-2.72f, 16.4f)
                lineToRelative(0.76f, 0.27f)
                arcToRelative(5.933f, 5.933f, 0f, false, false, 4.34f, -0.17f)
                lineTo(22f, 22.13f)
                curveToRelative(-1.05f, 0.55f, -2.24f, 0.87f, -3.5f, 0.87f)
                curveToRelative(-0.86f, 0f, -1.68f, -0.14f, -2.45f, -0.41f)
                lineTo(2f, 17.47f)
                lineToRelative(0.5f, -1.41f)
                lineToRelative(6.9f, 2.51f)
                lineToRelative(1.72f, -4.44f)
                lineToRelative(-3.57f, -3.73f)
                curveToRelative(-0.89f, -0.94f, -0.67f, -2.47f, 0.45f, -3.12f)
                lineToRelative(3.48f, -2.01f)
                curveToRelative(1.1f, -0.64f, 2.52f, -0.1f, 2.91f, 1.11f)
                lineToRelative(0.33f, 1.08f)
                arcToRelative(5.017f, 5.017f, 0f, false, false, 2.83f, 3.14f)
                lineToRelative(0.52f, -1.6f)
                lineToRelative(1.43f, 0.46f)
                lineToRelative(-1.12f, 3.45f)
                arcTo(7.029f, 7.029f, 0f, false, true, 13f, 8.59f)
                lineToRelative(-2.53f, 1.45f)
                lineToRelative(3.03f, 3.46f)
                lineToRelative(-2.22f, 5.76f)
                lineToRelative(3.09f, 1.12f)
                lineToRelative(2.1f, -6.44f)
                curveToRelative(0.46f, 0.18f, 0.94f, 0.31f, 1.44f, 0.41f)
                lineToRelative(-2.13f, 6.55f)
                close()
            }
        }.build()
        return _DownhillSkiing!!
    }

@Suppress("ObjectPropertyName")
private var _DownhillSkiing: ImageVector? = null
