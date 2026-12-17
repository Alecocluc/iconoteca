package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderRight20: ImageVector
    get() {
        if (_BorderRight20 != null) {
            return _BorderRight20!!
        }
        _BorderRight20 = ImageVector.Builder(
            name = "BorderRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(1.05f, 2.96f)
                arcToRelative(2f, 2f, 0f, false, false, 1.55f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.38f)
                arcToRelative(3f, 3f, 0f, false, true, -2.29f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.47f)
                close()
                moveToRelative(10.61f, 2.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, -0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.6f)
                arcTo(2f, 2f, 0f, false, false, 16f, 14f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.6f, -1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.38f)
                arcTo(3f, 3f, 0f, false, true, 17f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -2.34f, 2.93f)
                close()
                moveTo(3.06f, 5.4f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, -2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.58f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.59f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                close()
                moveTo(12f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(11.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _BorderRight20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderRight20: ImageVector? = null
