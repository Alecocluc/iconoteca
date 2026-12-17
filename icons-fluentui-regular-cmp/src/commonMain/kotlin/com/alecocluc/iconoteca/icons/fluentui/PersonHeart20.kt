package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHeart20: ImageVector
    get() {
        if (_PersonHeart20 != null) {
            return _PersonHeart20!!
        }
        _PersonHeart20 = ImageVector.Builder(
            name = "PersonHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(6f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.95f, 0f, 1.88f, -0.1f, 2.72f, -0.31f)
                lineToRelative(-0.78f, -0.86f)
                curveToRelative(-0.6f, 0.11f, -1.26f, 0.17f, -1.94f, 0.17f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, -4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, true, 3f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.3f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 0.69f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10.5f, 1f)
                lineToRelative(-0.63f, -0.49f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.24f, 3.5f)
                lineToRelative(3.5f, 3.83f)
                curveToRelative(0.2f, 0.22f, 0.54f, 0.22f, 0.74f, 0f)
                lineToRelative(3.5f, -3.83f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.24f, -3.5f)
                lineToRelative(-0.63f, 0.5f)
                close()
            }
        }.build()
        return _PersonHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart20: ImageVector? = null
