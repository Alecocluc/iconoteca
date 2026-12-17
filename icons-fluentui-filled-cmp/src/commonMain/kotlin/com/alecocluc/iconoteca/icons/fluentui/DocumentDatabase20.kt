package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentDatabase20: ImageVector
    get() {
        if (_DocumentDatabase20 != null) {
            return _DocumentDatabase20!!
        }
        _DocumentDatabase20 = ImageVector.Builder(
            name = "DocumentDatabase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(0.3f, -0.43f, 0.5f, -0.93f, 0.5f, -1.5f)
                verticalLineTo(10.3f)
                curveToRelative(-0.11f, -1.42f, -1.4f, -2.36f, -2.65f, -2.83f)
                arcTo(8.86f, 8.86f, 0f, false, false, 4f, 7.12f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(6.88f, 8.12f)
                curveToRelative(0.4f, 0.07f, 0.78f, 0.17f, 1.12f, 0.3f)
                curveToRelative(1.2f, 0.45f, 2f, 1.21f, 2f, 2.08f)
                curveToRelative(0f, 1.38f, -2.01f, 2.5f, -4.5f, 2.5f)
                reflectiveCurveTo(1f, 11.88f, 1f, 10.5f)
                reflectiveCurveTo(3.01f, 8f, 5.5f, 8f)
                curveToRelative(0.48f, 0f, 0.94f, 0.04f, 1.38f, 0.12f)
                close()
                moveTo(5.5f, 14f)
                curveToRelative(1.38f, 0f, 2.68f, -0.3f, 3.67f, -0.86f)
                curveToRelative(0.3f, -0.16f, 0.58f, -0.36f, 0.83f, -0.59f)
                verticalLineToRelative(3.95f)
                curveToRelative(0f, 1.38f, -2.01f, 2.5f, -4.5f, 2.5f)
                reflectiveCurveTo(1f, 17.88f, 1f, 16.5f)
                verticalLineToRelative(-3.95f)
                curveToRelative(0.25f, 0.23f, 0.54f, 0.43f, 0.83f, 0.6f)
                curveToRelative(1f, 0.54f, 2.29f, 0.85f, 3.67f, 0.85f)
                close()
            }
        }.build()
        return _DocumentDatabase20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDatabase20: ImageVector? = null
