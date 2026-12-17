package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Blur28: ImageVector
    get() {
        if (_Blur28 != null) {
            return _Blur28!!
        }
        _Blur28 = ImageVector.Builder(
            name = "Blur28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14f)
                arcToRelative(11f, 11f, 0f, false, true, 16.55f, -9.5f)
                horizontalLineTo(14f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                verticalLineTo(23f)
                horizontalLineToRelative(6.33f)
                arcTo(11f, 11f, 0f, false, true, 3f, 14f)
                close()
                moveToRelative(17.98f, -8.5f)
                curveToRelative(0.55f, 0.45f, 1.05f, 0.95f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(6.98f)
                close()
                moveToRelative(3.06f, 4f)
                curveToRelative(-0.23f, -0.52f, -0.5f, -1.02f, -0.82f, -1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(10.04f)
                close()
                moveToRelative(0.4f, 1f)
                curveToRelative(0.15f, 0.49f, 0.28f, 0.99f, 0.38f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(10.43f)
                close()
                moveTo(25f, 14f)
                curveToRelative(0f, -0.34f, -0.02f, -0.67f, -0.04f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(10.99f)
                lineTo(25f, 14f)
                close()
                moveToRelative(-0.1f, 1.5f)
                curveToRelative(-0.07f, 0.51f, -0.18f, 1.01f, -0.31f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(10.9f)
                close()
                moveToRelative(-1.37f, 4f)
                curveToRelative(0.28f, -0.48f, 0.52f, -0.98f, 0.72f, -1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(9.53f)
                close()
                moveToRelative(-0.66f, 1f)
                curveToRelative(-0.4f, 0.54f, -0.83f, 1.04f, -1.32f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(8.88f)
                close()
            }
        }.build()
        return _Blur28!!
    }

@Suppress("ObjectPropertyName")
private var _Blur28: ImageVector? = null
