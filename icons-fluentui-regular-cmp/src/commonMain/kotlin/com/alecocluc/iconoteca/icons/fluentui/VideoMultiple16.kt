package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple16: ImageVector
    get() {
        if (_VideoMultiple16 != null) {
            return _VideoMultiple16!!
        }
        _VideoMultiple16 = ImageVector.Builder(
            name = "VideoMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(4f)
                curveToRelative(1.2f, 0f, 2.2f, 0.84f, 2.44f, 1.96f)
                lineToRelative(1.12f, -0.75f)
                curveToRelative(0.83f, -0.55f, 1.95f, 0.04f, 1.95f, 1.04f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1f, -1.12f, 1.6f, -1.95f, 1.04f)
                lineToRelative(-1.12f, -0.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9f, 3.38f)
                lineToRelative(1.62f, 1.08f)
                curveToRelative(0.16f, 0.1f, 0.39f, -0.01f, 0.39f, -0.21f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(12f, 6.11f)
                verticalLineToRelative(2.76f)
                close()
                moveTo(5.5f, 4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(2f, 5.5f)
                curveToRelative(-0.6f, 0.46f, -1f, 1.18f, -1f, 2f)
                verticalLineToRelative(2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 5.5f, 14f)
                horizontalLineToRelative(2f)
                curveToRelative(0.82f, 0f, 1.54f, -0.4f, 2f, -1f)
                horizontalLineToRelative(-4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _VideoMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple16: ImageVector? = null
