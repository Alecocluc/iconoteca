package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderInside20: ImageVector
    get() {
        if (_BorderInside20 != null) {
            return _BorderInside20!!
        }
        _BorderInside20 = ImageVector.Builder(
            name = "BorderInside20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4.05f, 5.54f)
                arcToRelative(2f, 2f, 0f, false, true, 1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, -0.38f)
                arcToRelative(3f, 3f, 0f, false, false, -2.29f, 2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.47f)
                close()
                moveToRelative(0f, 8.92f)
                arcToRelative(2f, 2f, 0f, false, false, 1.55f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.38f)
                arcToRelative(3f, 3f, 0f, false, true, -2.29f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.47f)
                close()
                moveTo(14.66f, 3.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, 0.6f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.66f)
                arcToRelative(3f, 3f, 0f, false, false, -2.27f, -2.27f)
                close()
                moveToRelative(1.29f, 11.4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.55f, 1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.38f)
                arcToRelative(3f, 3f, 0f, false, false, 2.29f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0.47f)
                close()
                moveTo(16.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(3f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(2.5f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _BorderInside20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderInside20: ImageVector? = null
