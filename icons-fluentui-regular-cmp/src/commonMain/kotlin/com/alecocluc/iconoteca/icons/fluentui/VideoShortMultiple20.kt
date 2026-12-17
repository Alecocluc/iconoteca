package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShortMultiple20: ImageVector
    get() {
        if (_VideoShortMultiple20 != null) {
            return _VideoShortMultiple20!!
        }
        _VideoShortMultiple20 = ImageVector.Builder(
            name = "VideoShortMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.76f)
                curveToRelative(0.61f, 0.55f, 1f, 1.35f, 1f, 2.24f)
                verticalLineToRelative(6f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(9f)
                curveToRelative(-0.89f, 0f, -1.69f, -0.4f, -2.24f, -1f)
                horizontalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(4.76f)
                close()
                moveTo(11f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.51f, -0.86f)
                lineToRelative(2.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.72f)
                lineToRelative(-2.5f, 1.5f)
                arcTo(1f, 1f, 0f, false, true, 7f, 10.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _VideoShortMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShortMultiple20: ImageVector? = null
