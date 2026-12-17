package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderLeft20: ImageVector
    get() {
        if (_BorderLeft20 != null) {
            return _BorderLeft20!!
        }
        _BorderLeft20 = ImageVector.Builder(
            name = "BorderLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-1.05f, -2.96f)
                arcToRelative(2f, 2f, 0f, false, false, -1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.38f)
                arcToRelative(3f, 3f, 0f, false, true, 2.29f, 2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.47f)
                close()
                moveTo(5.34f, 3.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.6f)
                arcTo(2f, 2f, 0f, false, false, 4f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.6f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.38f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.34f, -2.93f)
                close()
                moveToRelative(11.6f, 11.52f)
                arcToRelative(3f, 3f, 0f, false, true, -2.36f, 2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.58f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.6f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.6f)
                close()
                moveTo(8f, 16.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BorderLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderLeft20: ImageVector? = null
