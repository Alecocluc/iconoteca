package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCircle20: ImageVector
    get() {
        if (_ArrowSyncCircle20 != null) {
            return _ArrowSyncCircle20!!
        }
        _ArrowSyncCircle20 = ImageVector.Builder(
            name = "ArrowSyncCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(8f, 7f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveToRelative(-8f, -2.5f)
                curveToRelative(1.02f, 0f, 1.9f, 0.62f, 2.3f, 1.5f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.6f, -0.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, 0.66f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 7.5f)
                close()
                moveToRelative(-3f, 4.3f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.16f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.66f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7f, 11.8f)
                close()
            }
        }.build()
        return _ArrowSyncCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle20: ImageVector? = null
