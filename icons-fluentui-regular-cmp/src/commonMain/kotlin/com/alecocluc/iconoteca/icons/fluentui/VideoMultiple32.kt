package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple32: ImageVector
    get() {
        if (_VideoMultiple32 != null) {
            return _VideoMultiple32!!
        }
        _VideoMultiple32 = ImageVector.Builder(
            name = "VideoMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10f, 6f)
                horizontalLineToRelative(8.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.4f, 3.57f)
                lineToRelative(3.22f, -2.15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 30f, 9.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 2f, -2.22f, 3.19f, -3.88f, 2.08f)
                lineToRelative(-3.22f, -2.14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 18.5f, 23f)
                horizontalLineTo(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-8f)
                close()
                moveTo(23f, 17.1f)
                lineToRelative(4.23f, 2.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, -0.41f)
                verticalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.41f)
                lineTo(23f, 11.9f)
                verticalLineToRelative(5.19f)
                close()
                moveTo(10f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 21f)
                horizontalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 8f)
                horizontalLineTo(10f)
                close()
                moveToRelative(-6f, 2.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(-1.2f, 0.81f, -2f, 2.19f, -2f, 3.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.75f, -2f)
                horizontalLineTo(10f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _VideoMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple32: ImageVector? = null
