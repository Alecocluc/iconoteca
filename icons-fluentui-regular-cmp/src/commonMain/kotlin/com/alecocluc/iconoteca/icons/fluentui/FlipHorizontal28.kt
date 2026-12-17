package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal28: ImageVector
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
                moveTo(25.88f, 23.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.35f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.43f, -0.32f)
                lineToRelative(9.5f, 20.5f)
                curveToRelative(0.1f, 0.24f, 0.09f, 0.5f, -0.05f, 0.72f)
                close()
                moveTo(16.5f, 6.15f)
                verticalLineTo(22.5f)
                horizontalLineToRelative(7.58f)
                lineTo(16.5f, 6.15f)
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
