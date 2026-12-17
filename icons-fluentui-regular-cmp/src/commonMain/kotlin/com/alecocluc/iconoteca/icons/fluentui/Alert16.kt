package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Alert16: ImageVector
    get() {
        if (_Alert16 != null) {
            return _Alert16!!
        }
        _Alert16 = ImageVector.Builder(
            name = "Alert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(1f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveTo(4.5f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.06f, 0.01f, 0.12f, 0.04f, 0.18f)
                lineToRelative(0.72f, 1.82f)
                horizontalLineTo(3.74f)
                lineToRelative(0.72f, -1.82f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4.5f, 9f)
                verticalLineTo(6.5f)
                close()
            }
        }.build()
        return _Alert16!!
    }

@Suppress("ObjectPropertyName")
private var _Alert16: ImageVector? = null
