package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple16: ImageVector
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
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 12f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 9.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 3f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(2f, 5.5f)
                verticalLineToRelative(4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 13f)
                horizontalLineToRelative(3f)
                curveToRelative(-0.46f, 0.6f, -1.18f, 1f, -2f, 1f)
                horizontalLineToRelative(-1f)
                arcTo(4.5f, 4.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.82f, 0.4f, -1.54f, 1f, -2f)
                close()
                moveToRelative(13f, -0.25f)
                curveToRelative(0f, -1f, -1.12f, -1.6f, -1.95f, -1.04f)
                lineToRelative(-1.05f, 0.7f)
                verticalLineToRelative(5.18f)
                lineToRelative(1.05f, 0.7f)
                curveToRelative(0.83f, 0.55f, 1.95f, -0.04f, 1.95f, -1.04f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _VideoMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple16: ImageVector? = null
