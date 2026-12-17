package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookDatabase16: ImageVector
    get() {
        if (_BookDatabase16 != null) {
            return _BookDatabase16!!
        }
        _BookDatabase16 = ImageVector.Builder(
            name = "BookDatabase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.5f)
                curveToRelative(-0.21f, -0.3f, -0.37f, -0.63f, -0.45f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.3f)
                verticalLineToRelative(0.02f)
                curveToRelative(0.09f, -1.13f, 0.93f, -1.96f, 1.83f, -2.46f)
                curveToRelative(0.24f, -0.14f, 0.5f, -0.26f, 0.78f, -0.36f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0.52f, 0f, 1.02f, 0.04f, 1.5f, 0.13f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(3f, 5.42f)
                arcTo(7.86f, 7.86f, 0f, false, false, 11.5f, 6f)
                curveTo(9.01f, 6f, 7f, 7.12f, 7f, 8.5f)
                reflectiveCurveTo(9.01f, 11f, 11.5f, 11f)
                reflectiveCurveTo(16f, 9.88f, 16f, 8.5f)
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
        return _BookDatabase16!!
    }

@Suppress("ObjectPropertyName")
private var _BookDatabase16: ImageVector? = null
