package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical16: ImageVector
    get() {
        if (_FlipVertical16 != null) {
            return _FlipVertical16!!
        }
        _FlipVertical16 = ImageVector.Builder(
            name = "FlipVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 1.12f)
                curveToRelative(0.22f, 0.13f, 0.35f, 0.37f, 0.35f, 0.63f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.32f, -1.43f)
                lineToRelative(9.5f, -4.5f)
                curveToRelative(0.23f, -0.1f, 0.5f, -0.1f, 0.72f, 0.05f)
                close()
                moveTo(6.1f, 5.5f)
                horizontalLineToRelative(5.41f)
                verticalLineTo(2.94f)
                lineTo(6.09f, 5.5f)
                close()
                moveToRelative(6.91f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, 0.45f)
                lineToRelative(-10f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 9f)
                horizontalLineToRelative(10f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _FlipVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical16: ImageVector? = null
