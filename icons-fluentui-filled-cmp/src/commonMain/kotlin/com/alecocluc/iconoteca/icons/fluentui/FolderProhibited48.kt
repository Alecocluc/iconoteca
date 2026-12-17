package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderProhibited48: ImageVector
    get() {
        if (_FolderProhibited48 != null) {
            return _FolderProhibited48!!
        }
        _FolderProhibited48 = ImageVector.Builder(
            name = "FolderProhibited48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.25f)
                curveTo(4f, 8.8f, 6.8f, 6f, 10.25f, 6f)
                horizontalLineToRelative(6.46f)
                curveToRelative(1f, 0f, 1.95f, 0.4f, 2.66f, 1.1f)
                lineToRelative(3.38f, 3.38f)
                lineToRelative(-5.15f, 5.15f)
                curveToRelative(-0.24f, 0.24f, -0.55f, 0.37f, -0.89f, 0.37f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.75f)
                close()
                moveToRelative(0f, 6.25f)
                verticalLineToRelative(16.25f)
                curveTo(4f, 38.2f, 6.8f, 41f, 10.25f, 41f)
                horizontalLineToRelative(13.8f)
                arcTo(13f, 13f, 0f, false, true, 44f, 24.62f)
                verticalLineToRelative(-7.37f)
                curveTo(43.99f, 13.8f, 41.2f, 11f, 37.74f, 11f)
                horizontalLineTo(25.77f)
                lineToRelative(-6.4f, 6.4f)
                curveToRelative(-0.7f, 0.7f, -1.66f, 1.1f, -2.66f, 1.1f)
                horizontalLineTo(4f)
                close()
                moveTo(35f, 45f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(0f, -2.5f)
                curveToRelative(-1.9f, 0f, -3.65f, -0.62f, -5.06f, -1.67f)
                lineToRelative(11.89f, -11.9f)
                arcTo(8.5f, 8.5f, 0f, false, true, 35f, 42.5f)
                close()
                moveToRelative(5.06f, -15.33f)
                lineToRelative(-11.89f, 11.9f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 11.9f, -11.9f)
                close()
            }
        }.build()
        return _FolderProhibited48!!
    }

@Suppress("ObjectPropertyName")
private var _FolderProhibited48: ImageVector? = null
