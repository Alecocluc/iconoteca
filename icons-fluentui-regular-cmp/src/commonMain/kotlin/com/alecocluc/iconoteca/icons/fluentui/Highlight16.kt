package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Highlight16: ImageVector
    get() {
        if (_Highlight16 != null) {
            return _Highlight16!!
        }
        _Highlight16 = ImageVector.Builder(
            name = "Highlight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.65f, -0.42f, 1.2f, -1f, 1.42f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                verticalLineToRelative(1.74f)
                curveToRelative(0f, 0.51f, -0.26f, 0.99f, -0.69f, 1.26f)
                lineToRelative(-4.54f, 2.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.91f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6f, 9f)
                verticalLineToRelative(4.58f)
                lineToRelative(3.77f, -2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, -0.42f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Highlight16!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight16: ImageVector? = null
