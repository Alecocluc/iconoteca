package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoNotStep: ImageVector
    get() {
        if (_DoNotStep != null) {
            return _DoNotStep!!
        }
        _DoNotStep = ImageVector.Builder(
            name = "DoNotStep",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(7.19f, 7.19f)
                curveToRelative(0.18f, 0.2f, 0.18f, 0.5f, -0.01f, 0.7f)
                arcToRelative(0.485f, 0.485f, 0f, false, true, -0.7f, 0f)
                lineTo(6.87f, 11.1f)
                curveToRelative(-0.11f, 0.4f, -0.26f, 0.78f, -0.45f, 1.12f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                arcToRelative(0.485f, 0.485f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.27f, -1.27f)
                curveToRelative(-0.24f, 0.29f, -0.5f, 0.56f, -0.77f, 0.8f)
                lineToRelative(1.28f, 1.28f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                curveToRelative(-0.1f, 0.1f, -0.23f, 0.15f, -0.36f, 0.15f)
                reflectiveCurveToRelative(-0.26f, -0.05f, -0.35f, -0.15f)
                lineToRelative(-1.38f, -1.38f)
                curveToRelative(-0.71f, 0.47f, -1.43f, 0.81f, -2.02f, 1.04f)
                arcTo(1.99f, 1.99f, 0f, false, false, 1f, 17.37f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.67f)
                curveToRelative(0.53f, 0f, 1.04f, -0.21f, 1.41f, -0.59f)
                lineToRelative(2.74f, -2.74f)
                lineToRelative(5.23f, 5.23f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveToRelative(16.41f, 12.17f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.48f, -4.48f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(-3.07f, 3.06f)
                close()
                moveToRelative(2.37f, -6.6f)
                lineToRelative(-4.48f, 4.48f)
                lineToRelative(-7.1f, -7.09f)
                lineToRelative(3.09f, -3.07f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(5.67f, 5.68f)
                close()
            }
        }.build()
        return _DoNotStep!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotStep: ImageVector? = null
