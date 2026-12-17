package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GasPump20: ImageVector
    get() {
        if (_GasPump20 != null) {
            return _GasPump20!!
        }
        _GasPump20 = ImageVector.Builder(
            name = "GasPump20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(8f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                close()
                moveToRelative(9f, 11f)
                verticalLineTo(17f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(9.17f)
                curveToRelative(0f, -0.33f, -0.1f, -0.64f, -0.3f, -0.9f)
                lineTo(15.6f, 6.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, -0.6f)
                lineToRelative(1.1f, 1.47f)
                curveToRelative(0.32f, 0.43f, 0.5f, 0.96f, 0.5f, 1.5f)
                verticalLineToRelative(4.33f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4f, 2f)
                close()
                moveToRelative(-8f, -11f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(7f, 5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _GasPump20!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump20: ImageVector? = null
