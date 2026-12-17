package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Key20: ImageVector
    get() {
        if (_Key20 != null) {
            return _Key20!!
        }
        _Key20 = ImageVector.Builder(
            name = "Key20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-2.5f, -4f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -5.38f, 6.67f)
                curveToRelative(0.06f, 0.27f, 0f, 0.5f, -0.14f, 0.64f)
                lineToRelative(-4.54f, 4.54f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 14.91f)
                verticalLineToRelative(1.59f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.18f)
                curveToRelative(0.5f, 0.13f, 1f, 0.18f, 1.5f, 0.18f)
                curveToRelative(3.08f, 0f, 5.5f, -2.42f, 5.5f, -5.5f)
                reflectiveCurveTo(15.58f, 2f, 12.5f, 2f)
                close()
                moveTo(8f, 7.5f)
                curveTo(8f, 4.98f, 9.98f, 3f, 12.5f, 3f)
                reflectiveCurveTo(17f, 4.98f, 17f, 7.5f)
                reflectiveCurveTo(15.02f, 12f, 12.5f, 12f)
                curveToRelative(-0.66f, 0f, -1.27f, -0.1f, -1.78f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0.45f)
                verticalLineToRelative(0.9f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(4.54f, -4.54f)
                curveToRelative(0.43f, -0.43f, 0.52f, -1.04f, 0.4f, -1.56f)
                curveToRelative(-0.06f, -0.3f, -0.09f, -0.63f, -0.09f, -0.96f)
                close()
            }
        }.build()
        return _Key20!!
    }

@Suppress("ObjectPropertyName")
private var _Key20: ImageVector? = null
