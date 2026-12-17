package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudDatabase20: ImageVector
    get() {
        if (_CloudDatabase20 != null) {
            return _CloudDatabase20!!
        }
        _CloudDatabase20 = ImageVector.Builder(
            name = "CloudDatabase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 3.18f, 2.54f)
                arcToRelative(5.64f, 5.64f, 0f, false, false, -1.32f, -0.54f)
                curveToRelative(-0.41f, -0.6f, -1.1f, -1f, -1.86f, -1f)
                horizontalLineToRelative(-0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                curveTo(13.45f, 5.32f, 12.11f, 4f, 10f, 4f)
                reflectiveCurveTo(6.55f, 5.32f, 6.35f, 7.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 10.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 13f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 10.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 4.9f, 7.18f, 3f, 10f, 3f)
                close()
                moveToRelative(7.47f, 11.28f)
                curveToRelative(-0.8f, 0.47f, -1.86f, 0.72f, -2.97f, 0.72f)
                curveToRelative(-1.1f, 0f, -2.16f, -0.25f, -2.97f, -0.72f)
                curveToRelative(-0.18f, -0.1f, -0.36f, -0.22f, -0.53f, -0.36f)
                verticalLineTo(17f)
                curveToRelative(0f, 1.1f, 1.57f, 2f, 3.5f, 2f)
                reflectiveCurveToRelative(3.5f, -0.9f, 3.5f, -2f)
                verticalLineToRelative(-3.08f)
                curveToRelative(-0.17f, 0.14f, -0.35f, 0.26f, -0.53f, 0.36f)
                close()
                moveTo(14.5f, 10f)
                curveToRelative(-1.93f, 0f, -3.5f, 0.9f, -3.5f, 2f)
                reflectiveCurveToRelative(1.57f, 2f, 3.5f, 2f)
                reflectiveCurveToRelative(3.5f, -0.9f, 3.5f, -2f)
                reflectiveCurveToRelative(-1.57f, -2f, -3.5f, -2f)
                close()
            }
        }.build()
        return _CloudDatabase20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDatabase20: ImageVector? = null
