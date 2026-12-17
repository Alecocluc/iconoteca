package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation12: ImageVector
    get() {
        if (_HatGraduation12 != null) {
            return _HatGraduation12!!
        }
        _HatGraduation12 = ImageVector.Builder(
            name = "HatGraduation12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.84f, 2.19f)
                arcToRelative(1.96f, 1.96f, 0f, false, false, -1.68f, 0f)
                lineTo(0.29f, 4.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.29f, 0.49f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(5.76f)
                lineToRelative(1f, 0.5f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.36f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, 0.28f, 0.24f)
                curveToRelative(0.19f, 0.16f, 0.46f, 0.36f, 0.8f, 0.56f)
                curveToRelative(0.66f, 0.4f, 1.63f, 0.82f, 2.75f, 0.82f)
                reflectiveCurveToRelative(2.09f, -0.42f, 2.76f, -0.82f)
                arcToRelative(6.74f, 6.74f, 0f, false, false, 1.07f, -0.8f)
                lineToRelative(0.02f, -0.02f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 9f)
                verticalLineTo(6.25f)
                lineToRelative(1.72f, -0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineTo(6.83f, 2.19f)
                close()
                moveToRelative(0.03f, 5.61f)
                lineTo(9f, 6.75f)
                verticalLineToRelative(2.03f)
                arcToRelative(4.86f, 4.86f, 0f, false, true, -0.76f, 0.54f)
                curveTo(7.66f, 9.67f, 6.88f, 10f, 6f, 10f)
                curveToRelative(-0.88f, 0f, -1.66f, -0.33f, -2.24f, -0.68f)
                arcTo(5.74f, 5.74f, 0f, false, true, 3f, 8.78f)
                verticalLineTo(6.75f)
                lineTo(5.13f, 7.8f)
                curveToRelative(0.55f, 0.28f, 1.2f, 0.28f, 1.74f, 0f)
                close()
                moveToRelative(-0.46f, -4.7f)
                lineToRelative(3.94f, 1.86f)
                lineToRelative(-3.92f, 1.95f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.86f, 0f)
                lineTo(1.65f, 4.96f)
                lineToRelative(3.94f, -1.87f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 0.82f, 0f)
                close()
                moveTo(2.15f, 9.35f)
                close()
            }
        }.build()
        return _HatGraduation12!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation12: ImageVector? = null
