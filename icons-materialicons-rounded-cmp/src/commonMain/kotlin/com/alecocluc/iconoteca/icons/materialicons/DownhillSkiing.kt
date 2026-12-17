package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DownhillSkiing: ImageVector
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
                curveToRelative(0.62f, 0.21f, 1.27f, 0.33f, 1.96f, 0.33f)
                arcToRelative(6f, 6f, 0f, false, false, 1.95f, -0.33f)
                curveToRelative(0.27f, -0.09f, 0.57f, -0.02f, 0.78f, 0.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.3f, 1.24f)
                curveToRelative(-0.76f, 0.27f, -1.58f, 0.41f, -2.43f, 0.41f)
                curveToRelative(-0.86f, 0f, -1.68f, -0.14f, -2.45f, -0.41f)
                lineTo(2.7f, 17.72f)
                arcToRelative(0.742f, 0.742f, 0f, false, true, -0.45f, -0.95f)
                curveToRelative(0.14f, -0.39f, 0.57f, -0.6f, 0.96f, -0.45f)
                lineToRelative(6.19f, 2.25f)
                lineToRelative(1.72f, -4.44f)
                lineToRelative(-3.57f, -3.73f)
                arcTo(2f, 2f, 0f, false, true, 8f, 7.28f)
                lineToRelative(3.48f, -2.01f)
                curveToRelative(1.1f, -0.64f, 2.52f, -0.1f, 2.91f, 1.11f)
                lineToRelative(0.33f, 1.08f)
                arcToRelative(5.017f, 5.017f, 0f, false, false, 2.83f, 3.14f)
                lineToRelative(0.29f, -0.89f)
                arcToRelative(0.748f, 0.748f, 0f, true, true, 1.42f, 0.47f)
                lineToRelative(-0.6f, 1.85f)
                curveToRelative(-0.17f, 0.52f, -0.72f, 0.82f, -1.24f, 0.65f)
                arcTo(7.03f, 7.03f, 0f, false, true, 13f, 8.58f)
                lineToRelative(-2.53f, 1.45f)
                lineToRelative(2.23f, 2.55f)
                curveToRelative(0.49f, 0.56f, 0.63f, 1.34f, 0.36f, 2.04f)
                lineToRelative(-1.78f, 4.63f)
                lineToRelative(3.09f, 1.12f)
                lineToRelative(2.1f, -6.44f)
                curveToRelative(0.46f, 0.18f, 0.94f, 0.31f, 1.44f, 0.41f)
                lineToRelative(-2.13f, 6.56f)
                close()
            }
        }.build()
        return _DownhillSkiing!!
    }

@Suppress("ObjectPropertyName")
private var _DownhillSkiing: ImageVector? = null
