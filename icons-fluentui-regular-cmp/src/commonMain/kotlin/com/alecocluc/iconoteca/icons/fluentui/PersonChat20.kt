package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonChat20: ImageVector
    get() {
        if (_PersonChat20 != null) {
            return _PersonChat20!!
        }
        _PersonChat20 = ImageVector.Builder(
            name = "PersonChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcToRelative(8.54f, 8.54f, 0f, false, false, 4f, 1.17f)
                lineToRelative(0.3f, -0.98f)
                arcToRelative(7.74f, 7.74f, 0f, false, true, -3.76f, -1.04f)
                arcTo(3.36f, 3.36f, 0f, false, true, 4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.66f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(14f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.68f, 3.94f)
                lineToRelative(-1.8f, 0.54f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.5f, -0.5f)
                lineToRelative(0.54f, -1.8f)
                arcTo(4.5f, 4.5f, 0f, true, true, 19f, 14.5f)
                close()
                moveTo(12.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PersonChat20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonChat20: ImageVector? = null
