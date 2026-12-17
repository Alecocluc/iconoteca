package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Balloon20: ImageVector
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
                moveToRelative(5.57f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.14f, 1f)
                curveToRelative(0.81f, 0.11f, 1.46f, 0.76f, 1.57f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.14f)
                arcTo(2.86f, 2.86f, 0f, false, false, 10.56f, 4f)
                close()
            }
        }.build()
        return _Balloon20!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon20: ImageVector? = null
