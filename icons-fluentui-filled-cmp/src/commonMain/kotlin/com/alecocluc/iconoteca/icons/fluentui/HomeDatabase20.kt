package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeDatabase20: ImageVector
    get() {
        if (_HomeDatabase20 != null) {
            return _HomeDatabase20!!
        }
        _HomeDatabase20 = ImageVector.Builder(
            name = "HomeDatabase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.3f, 0.27f, 0.48f, 0.64f, 0.5f, 1.03f)
                arcTo(7.75f, 7.75f, 0f, false, false, 14.5f, 8f)
                curveToRelative(-1.38f, 0f, -2.68f, 0.3f, -3.67f, 0.86f)
                curveToRelative(-0.9f, 0.5f, -1.74f, 1.33f, -1.82f, 2.46f)
                lineTo(9f, 11.3f)
                verticalLineToRelative(5.19f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, 0.18f, -0.84f, 0.5f, -1.12f)
                lineTo(9f, 2.39f)
                close()
                moveToRelative(8f, 7.03f)
                arcTo(7.86f, 7.86f, 0f, false, false, 14.5f, 9f)
                curveToRelative(-2.49f, 0f, -4.5f, 1.12f, -4.5f, 2.5f)
                reflectiveCurveToRelative(2.01f, 2.5f, 4.5f, 2.5f)
                reflectiveCurveToRelative(4.5f, -1.12f, 4.5f, -2.5f)
                curveToRelative(0f, -0.87f, -0.8f, -1.63f, -2f, -2.08f)
                close()
                moveToRelative(1.17f, 4.72f)
                curveToRelative(-1f, 0.55f, -2.29f, 0.86f, -3.67f, 0.86f)
                reflectiveCurveToRelative(-2.68f, -0.3f, -3.67f, -0.86f)
                curveToRelative(-0.29f, -0.16f, -0.58f, -0.36f, -0.83f, -0.59f)
                verticalLineToRelative(2.95f)
                curveToRelative(0f, 1.38f, 2.01f, 2.5f, 4.5f, 2.5f)
                reflectiveCurveToRelative(4.5f, -1.12f, 4.5f, -2.5f)
                arcToRelative(2959.09f, 2959.09f, 0f, false, true, 0f, -2.95f)
                curveToRelative(-0.25f, 0.23f, -0.54f, 0.43f, -0.83f, 0.6f)
                close()
            }
        }.build()
        return _HomeDatabase20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeDatabase20: ImageVector? = null
