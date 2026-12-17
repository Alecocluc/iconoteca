package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Counter20: ImageVector
    get() {
        if (_Counter20 != null) {
            return _Counter20!!
        }
        _Counter20 = ImageVector.Builder(
            name = "Counter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(3.5f, 9f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(13f)
                close()
                moveTo(6f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, -0.28f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(2.21f, 2.21f, 0f, false, true, -1.14f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.97f)
                curveToRelative(0.34f, -0.09f, 0.64f, -0.23f, 0.88f, -0.37f)
                verticalLineTo(16f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(3f)
                horizontalLineTo(12f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Counter20!!
    }

@Suppress("ObjectPropertyName")
private var _Counter20: ImageVector? = null
