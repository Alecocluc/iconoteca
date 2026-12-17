package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Sick: ImageVector
    get() {
        if (_Sick != null) {
            return _Sick!!
        }
        _Sick = ImageVector.Builder(
            name = "Sick",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.32f, 10.56f)
                lineTo(8.38f, 9.5f)
                lineTo(7.32f, 8.44f)
                lineToRelative(1.06f, -1.06f)
                lineTo(10.5f, 9.5f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(-1.06f, -1.06f)
                close()
                moveTo(4.5f, 9f)
                curveToRelative(0.03f, 0f, 0.05f, 0.01f, 0.08f, 0.01f)
                arcTo(8.002f, 8.002f, 0f, false, true, 12f, 4f)
                curveToRelative(2.19f, 0f, 4.16f, 0.88f, 5.61f, 2.3f)
                curveToRelative(0.15f, -0.6f, 0.45f, -1.29f, 0.81f, -1.96f)
                arcTo(9.965f, 9.965f, 0f, false, false, 11.99f, 2f)
                curveToRelative(-4.88f, 0f, -8.94f, 3.51f, -9.81f, 8.14f)
                curveTo(2.74f, 9.44f, 3.59f, 9f, 4.5f, 9f)
                close()
                moveTo(21f, 10.5f)
                curveToRelative(-0.42f, 0f, -0.82f, -0.09f, -1.19f, -0.22f)
                curveToRelative(0.12f, 0.55f, 0.19f, 1.13f, 0.19f, 1.72f)
                curveToRelative(0f, 4.42f, -3.58f, 8f, -8f, 8f)
                curveToRelative(-3.36f, 0f, -6.23f, -2.07f, -7.42f, -5.01f)
                curveToRelative(-0.03f, 0f, -0.05f, 0.01f, -0.08f, 0.01f)
                curveToRelative(-0.52f, 0f, -1.04f, -0.14f, -1.5f, -0.4f)
                curveToRelative(-0.32f, -0.18f, -0.59f, -0.42f, -0.82f, -0.7f)
                curveToRelative(0.89f, 4.61f, 4.93f, 8.1f, 9.8f, 8.1f)
                curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
                curveToRelative(0f, -0.55f, -0.06f, -1.09f, -0.14f, -1.62f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.86f, 0.12f)
                close()
                moveTo(21f, 3f)
                reflectiveCurveToRelative(-2f, 2.9f, -2f, 4f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-2f, -4f, -2f, -4f)
                close()
                moveToRelative(-5.38f, 4.38f)
                lineTo(13.5f, 9.5f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-1.06f, -1.06f)
                close()
                moveTo(8.56f, 17f)
                curveToRelative(0.69f, -1.19f, 1.97f, -2f, 3.44f, -2f)
                reflectiveCurveToRelative(2.75f, 0.81f, 3.44f, 2f)
                horizontalLineToRelative(1.68f)
                curveToRelative(-0.8f, -2.05f, -2.79f, -3.5f, -5.12f, -3.5f)
                curveToRelative(-0.87f, 0f, -1.7f, 0.2f, -2.43f, 0.57f)
                lineTo(5.99f, 12f)
                curveToRelative(0f, -0.52f, -0.26f, -1.02f, -0.74f, -1.29f)
                curveToRelative(-0.72f, -0.41f, -1.63f, -0.17f, -2.05f, 0.55f)
                curveToRelative(-0.41f, 0.72f, -0.17f, 1.63f, 0.55f, 2.05f)
                curveToRelative(0.48f, 0.28f, 1.05f, 0.25f, 1.49f, 0f)
                lineToRelative(2.97f, 1.72f)
                curveToRelative(-0.57f, 0.53f, -1.03f, 1.21f, -1.33f, 1.97f)
                horizontalLineToRelative(1.68f)
                close()
            }
        }.build()
        return _Sick!!
    }

@Suppress("ObjectPropertyName")
private var _Sick: ImageVector? = null
