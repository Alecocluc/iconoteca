package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Balloon20: ImageVector
    get() {
        if (_Balloon20 != null) {
            return _Balloon20!!
        }
        _Balloon20 = ImageVector.Builder(
            name = "Balloon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.57f, -0.43f)
                arcToRelative(2.86f, 2.86f, 0f, false, true, 2.42f, 2.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.14f)
                arcTo(1.86f, 1.86f, 0f, false, false, 10.43f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.57f)
                close()
                moveTo(5f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                curveToRelative(0f, 1.87f, -0.66f, 3.6f, -1.6f, 4.86f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -2.9f, 2.1f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.05f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -2.9f, -2.09f)
                curveTo(5.66f, 10.6f, 5f, 8.86f, 5f, 7f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                curveToRelative(0f, 1.64f, 0.59f, 3.16f, 1.4f, 4.27f)
                curveTo(8.24f, 12.4f, 9.23f, 13f, 10f, 13f)
                reflectiveCurveToRelative(1.76f, -0.6f, 2.6f, -1.73f)
                arcTo(7.31f, 7.31f, 0f, false, false, 14f, 7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _Balloon20!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon20: ImageVector? = null
