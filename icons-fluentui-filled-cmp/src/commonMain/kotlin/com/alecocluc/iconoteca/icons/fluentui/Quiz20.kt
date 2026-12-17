package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Quiz20: ImageVector
    get() {
        if (_Quiz20 != null) {
            return _Quiz20!!
        }
        _Quiz20 = ImageVector.Builder(
            name = "Quiz20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(5.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(8f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                lineToRelative(-2f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.4f)
                lineTo(6.99f, 9f)
                horizontalLineToRelative(2.02f)
                lineToRelative(0.53f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, -0.4f)
                lineToRelative(-2f, -4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 5f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13f, 5f)
                close()
                moveTo(8.56f, 8f)
                horizontalLineTo(7.44f)
                lineTo(8f, 6.73f)
                lineTo(8.56f, 8f)
                close()
            }
        }.build()
        return _Quiz20!!
    }

@Suppress("ObjectPropertyName")
private var _Quiz20: ImageVector? = null
