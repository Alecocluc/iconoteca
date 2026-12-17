package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleImage16: ImageVector
    get() {
        if (_CircleImage16 != null) {
            return _CircleImage16!!
        }
        _CircleImage16 = ImageVector.Builder(
            name = "CircleImage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-1.47f, 5.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-1.73f, 1.73f)
                arcTo(1f, 1f, 0f, false, false, 8f, 13f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.26f, -0.03f)
                lineToRelative(-1.73f, -1.73f)
                close()
                moveTo(8f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.03f, 0.26f)
                lineToRelative(1.73f, -1.73f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineToRelative(1.73f, 1.73f)
                arcTo(1f, 1f, 0f, false, false, 13f, 12f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(8f)
                close()
                moveTo(6.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, 4f)
                horizontalLineToRelative(-1f)
                arcTo(3.5f, 3.5f, 0f, true, false, 5f, 8.66f)
                verticalLineToRelative(1.08f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 1f)
                close()
                moveToRelative(5f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _CircleImage16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage16: ImageVector? = null
