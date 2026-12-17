package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideSearch24: ImageVector
    get() {
        if (_SlideSearch24 != null) {
            return _SlideSearch24!!
        }
        _SlideSearch24 = ImageVector.Builder(
            name = "SlideSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 20f)
                horizontalLineToRelative(-6.78f)
                lineToRelative(-2.04f, -2.05f)
                curveToRelative(0.36f, -0.74f, 0.57f, -1.57f, 0.57f, -2.45f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.46f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -0.68f, -1.5f)
                horizontalLineToRelative(7.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.66f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -6.66f, 0.26f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(5.5f, 20f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 5.5f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _SlideSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSearch24: ImageVector? = null
