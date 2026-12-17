package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hourglass12: ImageVector
    get() {
        if (_Hourglass12 != null) {
            return _Hourglass12!!
        }
        _Hourglass12 = ImageVector.Builder(
            name = "Hourglass12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.55f, 1f)
                curveToRelative(0.8f, 0f, 1.56f, 0.67f, 1.43f, 1.57f)
                arcTo(4.29f, 4.29f, 0f, false, true, 8.71f, 5.2f)
                curveTo(8.54f, 5.38f, 8f, 5.73f, 8f, 6f)
                reflectiveCurveToRelative(0.54f, 0.62f, 0.71f, 0.79f)
                arcToRelative(4.29f, 4.29f, 0f, false, true, 1.27f, 2.64f)
                curveToRelative(0.13f, 0.9f, -0.62f, 1.57f, -1.43f, 1.57f)
                horizontalLineTo(3.44f)
                curveToRelative(-0.8f, 0f, -1.55f, -0.67f, -1.43f, -1.57f)
                curveToRelative(0.2f, -1.38f, 0.75f, -2.13f, 1.27f, -2.64f)
                curveToRelative(0.17f, -0.17f, 0.72f, -0.52f, 0.72f, -0.79f)
                reflectiveCurveToRelative(-0.55f, -0.62f, -0.72f, -0.79f)
                arcToRelative(4.29f, 4.29f, 0f, false, true, -1.27f, -2.64f)
                curveTo(1.89f, 1.67f, 2.64f, 1f, 3.44f, 1f)
                horizontalLineToRelative(5.11f)
                close()
                moveTo(3.44f, 2f)
                curveToRelative(-0.3f, 0f, -0.47f, 0.23f, -0.44f, 0.43f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, 0.98f, 2.07f)
                curveTo(4.42f, 4.93f, 5f, 5.32f, 5f, 6f)
                reflectiveCurveToRelative(-0.58f, 1.07f, -1.02f, 1.5f)
                curveToRelative(-0.39f, 0.39f, -0.82f, 0.94f, -0.98f, 2.07f)
                curveToRelative(-0.03f, 0.2f, 0.14f, 0.43f, 0.44f, 0.43f)
                horizontalLineToRelative(5.11f)
                curveToRelative(0.3f, 0f, 0.47f, -0.23f, 0.44f, -0.43f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -0.98f, -2.07f)
                curveTo(7.57f, 7.07f, 7f, 6.68f, 7f, 6f)
                reflectiveCurveTo(7.57f, 4.93f, 8f, 4.5f)
                curveToRelative(0.4f, -0.39f, 0.83f, -0.94f, 0.98f, -2.07f)
                curveToRelative(0.03f, -0.2f, -0.14f, -0.43f, -0.44f, -0.43f)
                horizontalLineTo(3.44f)
                close()
                moveTo(6f, 6.05f)
                curveToRelative(0.01f, 0.73f, 0.38f, 1.24f, 0.65f, 1.54f)
                lineToRelative(0.38f, 0.36f)
                lineToRelative(0.28f, 0.26f)
                curveToRelative(0.18f, 0.18f, 0.37f, 0.4f, 0.52f, 0.79f)
                horizontalLineTo(4.17f)
                curveToRelative(0.14f, -0.39f, 0.34f, -0.61f, 0.52f, -0.79f)
                lineToRelative(0.28f, -0.26f)
                lineToRelative(0.37f, -0.36f)
                curveToRelative(0.27f, -0.3f, 0.64f, -0.8f, 0.66f, -1.54f)
                close()
                moveTo(7.83f, 3f)
                curveToRelative(-0.15f, 0.39f, -0.34f, 0.61f, -0.52f, 0.79f)
                lineToRelative(-0.28f, 0.26f)
                lineToRelative(-0.38f, 0.36f)
                curveToRelative(-0.27f, 0.3f, -0.64f, 0.8f, -0.65f, 1.54f)
                arcToRelative(2.32f, 2.32f, 0f, false, false, -0.66f, -1.54f)
                arcToRelative(5.82f, 5.82f, 0f, false, false, -0.37f, -0.36f)
                lineTo(4.7f, 3.8f)
                curveToRelative(-0.18f, -0.18f, -0.38f, -0.4f, -0.52f, -0.79f)
                horizontalLineToRelative(3.66f)
                close()
            }
        }.build()
        return _Hourglass12!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass12: ImageVector? = null
