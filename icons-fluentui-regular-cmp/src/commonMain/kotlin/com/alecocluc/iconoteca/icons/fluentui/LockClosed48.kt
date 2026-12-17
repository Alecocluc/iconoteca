package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosed48: ImageVector
    get() {
        if (_LockClosed48 != null) {
            return _LockClosed48!!
        }
        _LockClosed48 = ImageVector.Builder(
            name = "LockClosed48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                verticalLineToRelative(5f)
                curveToRelative(3.34f, 0.14f, 6f, 2.88f, 6f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(39f, 41.2f, 36.2f, 44f, 32.75f, 44f)
                horizontalLineToRelative(-17.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 9f, 37.75f)
                verticalLineToRelative(-13.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6f, -6.24f)
                verticalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                close()
                moveToRelative(-8.75f, 16.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(17.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-13.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-17.5f)
                close()
                moveToRelative(8.75f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(0f, -22f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.5f, 6.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 24f, 6.5f)
                close()
            }
        }.build()
        return _LockClosed48!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed48: ImageVector? = null
