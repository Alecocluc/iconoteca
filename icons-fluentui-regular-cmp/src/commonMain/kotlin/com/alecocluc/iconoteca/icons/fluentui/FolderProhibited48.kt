package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderProhibited48: ImageVector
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
                moveTo(6.5f, 12.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(10.21f)
                curveToRelative(0.34f, 0f, 0.65f, -0.13f, 0.89f, -0.37f)
                lineToRelative(3.38f, -3.38f)
                lineToRelative(-3.38f, -3.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.89f, -0.37f)
                horizontalLineToRelative(-6.46f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                close()
                moveToRelative(-2.5f, 0f)
                curveTo(4f, 8.8f, 6.8f, 6f, 10.25f, 6f)
                horizontalLineToRelative(6.46f)
                curveToRelative(1f, 0f, 1.95f, 0.4f, 2.66f, 1.1f)
                lineToRelative(3.9f, 3.9f)
                horizontalLineToRelative(14.48f)
                curveTo(41.2f, 11f, 44f, 13.8f, 44f, 17.25f)
                verticalLineToRelative(7.37f)
                curveToRelative(-0.75f, -0.72f, -1.6f, -1.36f, -2.5f, -1.88f)
                verticalLineToRelative(-5.49f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(23.27f)
                lineToRelative(-3.9f, 3.9f)
                curveToRelative(-0.7f, 0.7f, -1.66f, 1.1f, -2.66f, 1.1f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(16.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(22.8f)
                curveToRelative(0.33f, 0.88f, 0.74f, 1.72f, 1.24f, 2.5f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineToRelative(-22.5f)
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
