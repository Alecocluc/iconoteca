package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Kitesurfing: ImageVector
    get() {
        if (_Kitesurfing != null) {
            return _Kitesurfing!!
        }
        _Kitesurfing = ImageVector.Builder(
            name = "Kitesurfing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(10.03f, 0.97f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineTo(20.06f, 1f)
                horizontalLineToRelative(-2.12f)
                lineToRelative(-1.91f, 1.91f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                close()
                moveTo(19.15f, 12f)
                curveToRelative(-1.29f, 0f, -3.11f, 0.53f, -5.06f, 1.38f)
                lineTo(13f, 12.16f)
                curveToRelative(-0.38f, -0.42f, -0.92f, -0.66f, -1.49f, -0.66f)
                horizontalLineTo(9.6f)
                verticalLineTo(8f)
                horizontalLineTo(11f)
                curveToRelative(1.52f, 0f, 2.94f, -0.49f, 4.09f, -1.32f)
                curveToRelative(0.49f, -0.35f, 0.52f, -1.07f, 0.09f, -1.5f)
                curveToRelative(-0.35f, -0.35f, -0.9f, -0.38f, -1.3f, -0.09f)
                curveToRelative(-0.82f, 0.57f, -1.81f, 0.91f, -2.88f, 0.91f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(4.04f)
                curveToRelative(0f, 0.64f, 0.15f, 1.27f, 0.45f, 1.83f)
                lineTo(8f, 16.84f)
                curveToRelative(-0.53f, 0.38f, -1.03f, 0.78f, -1.49f, 1.17f)
                curveToRelative(0.68f, 0.58f, 1.55f, 0.99f, 2.49f, 0.99f)
                curveToRelative(1.2f, 0f, 2.27f, -0.66f, 3f, -1.5f)
                curveToRelative(0.73f, 0.84f, 1.8f, 1.5f, 3f, 1.5f)
                curveToRelative(0.33f, 0f, 0.65f, -0.05f, 0.96f, -0.14f)
                curveTo(18.81f, 16.9f, 21f, 14.72f, 21f, 13.28f)
                curveToRelative(0f, -1.03f, -1.01f, -1.28f, -1.85f, -1.28f)
                close()
                moveToRelative(-9.32f, 3.61f)
                lineTo(9f, 13.6f)
                lineToRelative(2.5f, -0.1f)
                lineToRelative(0.7f, 0.77f)
                curveToRelative(-0.56f, 0.28f, -1.78f, 0.96f, -2.37f, 1.34f)
                close()
                moveTo(22f, 22f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                curveToRelative(-0.87f, 0f, -1.73f, -0.24f, -2.53f, -0.7f)
                arcToRelative(0.954f, 0.954f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-1.59f, 0.9f, -3.47f, 0.9f, -5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-1.59f, 0.9f, -3.47f, 0.9f, -5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-0.8f, 0.46f, -1.66f, 0.7f, -2.53f, 0.7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                curveToRelative(1.15f, 0f, 2.3f, -0.31f, 3.33f, -0.94f)
                curveToRelative(1.66f, 1.11f, 3.78f, 1.01f, 5.58f, 0.14f)
                arcToRelative(6.36f, 6.36f, 0f, false, false, 6.09f, 0.05f)
                curveToRelative(0.95f, 0.5f, 1.97f, 0.75f, 3f, 0.75f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
            }
        }.build()
        return _Kitesurfing!!
    }

@Suppress("ObjectPropertyName")
private var _Kitesurfing: ImageVector? = null
