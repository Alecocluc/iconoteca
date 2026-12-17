package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Highlight16: ImageVector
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
                moveTo(3f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.45f, 6f)
                horizontalLineToRelative(0.1f)
                horizontalLineToRelative(-0.05f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, 0f)
                horizontalLineToRelative(0.1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14f, 4.5f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(2f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 0.51f, -0.26f, 0.99f, -0.69f, 1.26f)
                lineToRelative(-4.54f, 2.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                close()
            }
        }.build()
        return _Highlight16!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight16: ImageVector? = null
