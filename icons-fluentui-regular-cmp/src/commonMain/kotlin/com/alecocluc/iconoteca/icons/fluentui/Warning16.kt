package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning16: ImageVector
    get() {
        if (_Warning16 != null) {
            return _Warning16!!
        }
        _Warning16 = ImageVector.Builder(
            name = "Warning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.82f, 2.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.36f, 0f)
                lineToRelative(4.5f, 8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12.5f, 14f)
                horizontalLineToRelative(-9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.18f, -3.72f)
                lineToRelative(4.5f, -8f)
                close()
                moveToRelative(3.49f, 0.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.62f, 0f)
                lineToRelative(-4.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.31f, 2.24f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.23f)
                lineToRelative(-4.5f, -8f)
                close()
                moveTo(8f, 9.5f)
                arcTo(0.75f, 0.75f, 0f, true, true, 8f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(8f, 5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Warning16!!
    }

@Suppress("ObjectPropertyName")
private var _Warning16: ImageVector? = null
