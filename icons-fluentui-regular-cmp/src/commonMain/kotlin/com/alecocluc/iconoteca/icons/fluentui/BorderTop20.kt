package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderTop20: ImageVector
    get() {
        if (_BorderTop20 != null) {
            return _BorderTop20!!
        }
        _BorderTop20 = ImageVector.Builder(
            name = "BorderTop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(2.96f, -1.05f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.66f)
                arcToRelative(3f, 3f, 0f, false, true, -2.34f, 2.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.6f)
                close()
                moveToRelative(2.47f, -10.61f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, 0.2f)
                arcTo(2f, 2f, 0f, false, false, 14f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.95f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.66f)
                arcTo(3f, 3f, 0f, false, true, 6f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.93f, 2.34f)
                close()
                moveTo(5.4f, 16.94f)
                arcToRelative(3f, 3f, 0f, false, true, -2.36f, -2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.46f)
                arcToRelative(2f, 2f, 0f, false, false, 1.55f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.59f, 0.4f)
                close()
                moveTo(3.5f, 8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(13.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BorderTop20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTop20: ImageVector? = null
