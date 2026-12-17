package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShortMultiple16: ImageVector
    get() {
        if (_VideoShortMultiple16 != null) {
            return _VideoShortMultiple16!!
        }
        _VideoShortMultiple16 = ImageVector.Builder(
            name = "VideoShortMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 15f)
                horizontalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.13f, -1.19f)
                curveToRelative(0.36f, 0.12f, 0.74f, 0.19f, 1.13f, 0.19f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(9.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 3.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 1f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(6f, 5.75f)
                curveToRelative(0f, -0.6f, 0.65f, -0.95f, 1.15f, -0.64f)
                lineToRelative(2f, 1.25f)
                curveToRelative(0.46f, 0.3f, 0.46f, 0.98f, 0f, 1.27f)
                lineToRelative(-2f, 1.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 8.25f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _VideoShortMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShortMultiple16: ImageVector? = null
