package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PublishedWithChanges: ImageVector
    get() {
        if (_PublishedWithChanges != null) {
            return _PublishedWithChanges!!
        }
        _PublishedWithChanges = ImageVector.Builder(
            name = "PublishedWithChanges",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.6f, 19.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.73f)
                curveToRelative(1.83f, -1.47f, 3f, -3.71f, 3f, -6.23f)
                curveToRelative(0f, -4.07f, -3.06f, -7.44f, -7f, -7.93f)
                verticalLineTo(2.05f)
                curveToRelative(5.05f, 0.5f, 9f, 4.76f, 9f, 9.95f)
                curveToRelative(0f, 2.99f, -1.32f, 5.67f, -3.4f, 7.5f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -2.52f, 1.17f, -4.77f, 3f, -6.23f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.4f)
                arcTo(9.966f, 9.966f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.19f, 3.95f, 9.45f, 9f, 9.95f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-3.94f, -0.49f, -7f, -3.86f, -7f, -7.93f)
                close()
                moveToRelative(12.24f, -3.89f)
                lineToRelative(-5.66f, 5.66f)
                lineToRelative(-2.83f, -2.83f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(4.24f, 4.24f)
                lineToRelative(7.07f, -7.07f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _PublishedWithChanges!!
    }

@Suppress("ObjectPropertyName")
private var _PublishedWithChanges: ImageVector? = null
