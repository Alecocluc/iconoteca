package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowDatabase20: ImageVector
    get() {
        if (_WindowDatabase20 != null) {
            return _WindowDatabase20!!
        }
        _WindowDatabase20 = ImageVector.Builder(
            name = "WindowDatabase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(13f, 2.14f)
                curveToRelative(-0.47f, -0.09f, -0.97f, -0.14f, -1.5f, -0.14f)
                curveToRelative(-2.49f, 0f, -4.5f, 1.12f, -4.5f, 2.5f)
                reflectiveCurveToRelative(2.01f, 2.5f, 4.5f, 2.5f)
                reflectiveCurveToRelative(4.5f, -1.12f, 4.5f, -2.5f)
                curveToRelative(0f, -0.87f, -0.8f, -1.63f, -2f, -2.08f)
                curveToRelative(-0.3f, -0.11f, -0.64f, -0.2f, -1f, -0.28f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.5f, 10f)
                curveToRelative(1.38f, 0f, 2.68f, -0.3f, 3.67f, -0.86f)
                curveToRelative(0.29f, -0.16f, 0.58f, -0.36f, 0.83f, -0.59f)
                verticalLineToRelative(3.95f)
                curveToRelative(0f, 1.38f, -2.01f, 2.5f, -4.5f, 2.5f)
                reflectiveCurveTo(10f, 17.88f, 10f, 16.5f)
                verticalLineToRelative(-3.95f)
                curveToRelative(0.25f, 0.23f, 0.54f, 0.43f, 0.83f, 0.6f)
                curveToRelative(1f, 0.54f, 2.29f, 0.85f, 3.67f, 0.85f)
                close()
            }
        }.build()
        return _WindowDatabase20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDatabase20: ImageVector? = null
