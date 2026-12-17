package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Book48: ImageVector
    get() {
        if (_Book48 != null) {
            return _Book48!!
        }
        _Book48 = ImageVector.Builder(
            name = "Book48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 4f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 10.25f)
                verticalLineToRelative(27.5f)
                curveTo(8f, 41.2f, 10.8f, 44f, 14.25f, 44f)
                horizontalLineToRelative(24.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-24.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.68f, -3f)
                horizontalLineToRelative(27.18f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-26f)
                curveTo(40f, 6.8f, 37.2f, 4f, 33.75f, 4f)
                horizontalLineToRelative(-19.5f)
                close()
                moveTo(37.5f, 36f)
                horizontalLineToRelative(-27f)
                verticalLineTo(10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(36f)
                close()
                moveTo(16.25f, 10f)
                curveTo(15.01f, 10f, 14f, 11f, 14f, 12.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-15.5f)
                close()
                moveToRelative(0.25f, 6.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _Book48!!
    }

@Suppress("ObjectPropertyName")
private var _Book48: ImageVector? = null
