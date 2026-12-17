package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d48: ImageVector
    get() {
        if (_Space3d48 != null) {
            return _Space3d48!!
        }
        _Space3d48 = ImageVector.Builder(
            name = "Space3d48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(23f)
                horizontalLineToRelative(31f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 29.95f)
                lineToRelative(3.1f, -4.45f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4.45f)
                close()
                moveTo(10.81f, 31f)
                horizontalLineToRelative(6.5f)
                lineToRelative(1.73f, -5.5f)
                horizontalLineToRelative(-4.4f)
                lineTo(10.82f, 31f)
                close()
                moveTo(8.5f, 33.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(2.4f)
                lineToRelative(1.89f, -6f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(10.66f, 0f)
                lineToRelative(-1.88f, 6f)
                horizontalLineToRelative(13.44f)
                lineToRelative(-1.88f, -6f)
                horizontalLineToRelative(-9.68f)
                close()
                moveToRelative(12.3f, 0f)
                lineToRelative(1.88f, 6f)
                horizontalLineToRelative(2.41f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(33.5f)
                horizontalLineToRelative(-8.04f)
                close()
                moveTo(37.2f, 31f)
                lineToRelative(-3.84f, -5.5f)
                horizontalLineToRelative(-4.39f)
                lineToRelative(1.72f, 5.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(-9.13f, 0f)
                lineToRelative(-1.72f, -5.5f)
                horizontalLineToRelative(-4.68f)
                lineTo(19.94f, 31f)
                horizontalLineToRelative(8.12f)
                close()
                moveToRelative(11.44f, -1.05f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(-3.1f)
                lineToRelative(3.1f, 4.45f)
                close()
            }
        }.build()
        return _Space3d48!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d48: ImageVector? = null
