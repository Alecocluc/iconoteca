package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical28: ImageVector
    get() {
        if (_FlipVertical28 != null) {
            return _FlipVertical28!!
        }
        _FlipVertical28 = ImageVector.Builder(
            name = "FlipVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.65f, 2.12f)
                curveToRelative(0.22f, 0.14f, 0.35f, 0.37f, 0.35f, 0.63f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.32f, -1.43f)
                lineToRelative(20.5f, -9.5f)
                curveToRelative(0.24f, -0.1f, 0.5f, -0.09f, 0.72f, 0.05f)
                close()
                moveTo(6.15f, 11.5f)
                horizontalLineTo(22.5f)
                verticalLineTo(3.92f)
                lineTo(6.15f, 11.5f)
                close()
                moveTo(24f, 25.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 0.68f)
                lineToRelative(-20.5f, -9.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2.75f, 15f)
                horizontalLineToRelative(20.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _FlipVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical28: ImageVector? = null
