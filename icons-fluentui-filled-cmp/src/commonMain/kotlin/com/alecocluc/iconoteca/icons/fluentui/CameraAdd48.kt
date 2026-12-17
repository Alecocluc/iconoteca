package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraAdd48: ImageVector
    get() {
        if (_CameraAdd48 != null) {
            return _CameraAdd48!!
        }
        _CameraAdd48 = ImageVector.Builder(
            name = "CameraAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.8f, 9.19f)
                arcTo(4.25f, 4.25f, 0f, false, true, 20.52f, 7f)
                horizontalLineToRelative(6.96f)
                curveToRelative(1.55f, 0f, 2.97f, 0.84f, 3.72f, 2.19f)
                lineToRelative(1.29f, 2.31f)
                horizontalLineToRelative(3.76f)
                arcTo(5.75f, 5.75f, 0f, false, true, 42f, 17.25f)
                verticalLineToRelative(6.8f)
                arcToRelative(12.94f, 12.94f, 0f, false, false, -10.41f, -1.6f)
                arcToRelative(8f, 8f, 0f, true, false, -9.4f, 10.34f)
                arcToRelative(13.09f, 13.09f, 0f, false, false, 0.8f, 7.21f)
                horizontalLineTo(11.76f)
                arcTo(5.75f, 5.75f, 0f, false, true, 6f, 34.25f)
                verticalLineToRelative(-17f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, -5.75f)
                horizontalLineToRelative(3.76f)
                lineToRelative(1.29f, -2.31f)
                close()
                moveTo(24f, 19.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.15f, 10.88f)
                arcToRelative(13.05f, 13.05f, 0f, false, true, 6.4f, -7.04f)
                arcTo(5.5f, 5.5f, 0f, false, false, 24f, 19.5f)
                close()
                moveTo(35f, 46f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(0f, -18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _CameraAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAdd48: ImageVector? = null
