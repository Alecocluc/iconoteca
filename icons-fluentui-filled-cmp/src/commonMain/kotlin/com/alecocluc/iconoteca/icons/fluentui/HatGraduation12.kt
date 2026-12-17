package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduation12: ImageVector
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
                moveTo(5.16f, 2.19f)
                arcToRelative(1.96f, 1.96f, 0f, false, true, 1.68f, 0f)
                lineToRelative(4.87f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.01f, 0.9f)
                lineTo(6.87f, 7.8f)
                curveToRelative(-0.55f, 0.28f, -1.2f, 0.28f, -1.74f, 0f)
                lineTo(1f, 5.76f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.97f)
                arcTo(0.5f, 0.5f, 0f, false, true, 0.3f, 4.5f)
                lineToRelative(4.87f, -2.31f)
                close()
                moveTo(2f, 7.37f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.35f)
                lineToRelative(0.02f, 0.03f)
                arcToRelative(3.45f, 3.45f, 0f, false, false, 0.28f, 0.24f)
                curveToRelative(0.19f, 0.15f, 0.46f, 0.36f, 0.8f, 0.56f)
                curveToRelative(0.66f, 0.4f, 1.63f, 0.82f, 2.75f, 0.82f)
                reflectiveCurveToRelative(2.09f, -0.42f, 2.76f, -0.82f)
                arcToRelative(6.74f, 6.74f, 0f, false, false, 1.07f, -0.8f)
                lineToRelative(0.02f, -0.02f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 9f)
                verticalLineTo(7.37f)
                lineTo(7.32f, 8.7f)
                curveToRelative(-0.83f, 0.41f, -1.8f, 0.41f, -2.64f, 0f)
                lineTo(2f, 7.37f)
                close()
            }
        }.build()
        return _HatGraduation12!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation12: ImageVector? = null
