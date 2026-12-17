package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UpdateDisabled: ImageVector
    get() {
        if (_UpdateDisabled != null) {
            return _UpdateDisabled!!
        }
        _UpdateDisabled = ImageVector.Builder(
            name = "UpdateDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 20.49f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(2.31f, 2.31f)
                curveTo(3.57f, 8.56f, 3.05f, 10.09f, 3f, 11.74f)
                arcTo(9.003f, 9.003f, 0f, false, false, 12f, 21f)
                curveToRelative(1.76f, 0f, 3.39f, -0.52f, 4.78f, -1.39f)
                lineToRelative(2.29f, 2.29f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
                moveToRelative(-9.77f, -1.6f)
                curveToRelative(-2.78f, -0.49f, -5.04f, -2.71f, -5.58f, -5.47f)
                curveToRelative(-0.34f, -1.72f, -0.03f, -3.36f, 0.72f, -4.73f)
                lineToRelative(9.46f, 9.46f)
                arcToRelative(7.075f, 7.075f, 0f, false, true, -4.6f, 0.74f)
                close()
                moveTo(13f, 8f)
                verticalLineToRelative(2.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(7.72f, 6.23f)
                curveToRelative(-0.23f, 0.92f, -0.61f, 1.77f, -1.1f, 2.55f)
                lineToRelative(-1.47f, -1.47f)
                curveToRelative(0.27f, -0.5f, 0.49f, -1.03f, 0.63f, -1.59f)
                curveToRelative(0.11f, -0.42f, 0.51f, -0.72f, 0.95f, -0.72f)
                curveToRelative(0.65f, 0f, 1.15f, 0.61f, 0.99f, 1.23f)
                close()
                moveTo(7.24f, 4.41f)
                arcToRelative(8.915f, 8.915f, 0f, false, true, 5f, -1.41f)
                curveToRelative(2.65f, 0.07f, 5f, 1.28f, 6.6f, 3.16f)
                lineToRelative(1.31f, -1.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.36f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineToRelative(-4.29f)
                curveToRelative(-0.45f, 0f, -0.67f, -0.54f, -0.35f, -0.85f)
                lineToRelative(1.55f, -1.55f)
                curveTo(16.12f, 6.02f, 14.18f, 5f, 12f, 5f)
                curveToRelative(-1.2f, 0f, -2.33f, 0.31f, -3.32f, 0.85f)
                lineTo(7.24f, 4.41f)
                close()
            }
        }.build()
        return _UpdateDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _UpdateDisabled: ImageVector? = null
