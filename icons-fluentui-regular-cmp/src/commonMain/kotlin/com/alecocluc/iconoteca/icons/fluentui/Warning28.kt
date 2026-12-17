package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning28: ImageVector
    get() {
        if (_Warning28 != null) {
            return _Warning28!!
        }
        _Warning28 = ImageVector.Builder(
            name = "Warning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.74f, 4.9f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 6.52f, 0f)
                lineToRelative(8.24f, 14.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.26f, 5.6f)
                horizontalLineTo(5.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.26f, -5.6f)
                lineToRelative(8.24f, -14.5f)
                close()
                moveToRelative(5.21f, 0.74f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.9f, 0f)
                lineTo(3.8f, 20.14f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.96f, 3.36f)
                horizontalLineToRelative(16.48f)
                curveToRelative(1.73f, 0f, 2.81f, -1.86f, 1.96f, -3.36f)
                lineToRelative(-8.25f, -14.5f)
                close()
                moveTo(14f, 18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, -9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Warning28!!
    }

@Suppress("ObjectPropertyName")
private var _Warning28: ImageVector? = null
