package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal28: ImageVector
    get() {
        if (_FlipHorizontal28 != null) {
            return _FlipHorizontal28!!
        }
        _FlipHorizontal28 = ImageVector.Builder(
            name = "FlipHorizontal28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.84f, 23.54f)
                arcTo(1f, 1f, 0f, false, true, 25f, 24f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.91f, -0.41f)
                lineToRelative(9f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 0.95f)
                close()
                moveTo(17f, 7.66f)
                verticalLineTo(22f)
                horizontalLineToRelative(6.45f)
                lineTo(17f, 7.66f)
                close()
                moveTo(2.75f, 24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, -1.07f)
                lineToRelative(9.5f, -20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.43f, 0.32f)
                verticalLineToRelative(20.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _FlipHorizontal28!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal28: ImageVector? = null
