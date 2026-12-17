package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete28: ImageVector
    get() {
        if (_Delete28 != null) {
            return _Delete28!!
        }
        _Delete28 = ImageVector.Builder(
            name = "Delete28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 6f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveTo(10f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                horizontalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.31f)
                lineToRelative(-1.22f, 14.6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 17.5f, 26f)
                horizontalLineTo(10.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.23f, -3.9f)
                lineTo(5.06f, 7.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(10f)
                close()
                moveTo(7.77f, 21.98f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.74f, 2.52f)
                horizontalLineToRelative(6.98f)
                curveToRelative(1.43f, 0f, 2.62f, -1.1f, 2.74f, -2.52f)
                lineToRelative(1.2f, -14.48f)
                horizontalLineTo(6.57f)
                lineToRelative(1.2f, 14.48f)
                close()
                moveTo(11.75f, 11f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Delete28!!
    }

@Suppress("ObjectPropertyName")
private var _Delete28: ImageVector? = null
