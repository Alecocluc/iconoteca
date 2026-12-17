package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSecurity20: ImageVector
    get() {
        if (_VideoSecurity20 != null) {
            return _VideoSecurity20!!
        }
        _VideoSecurity20 = ImageVector.Builder(
            name = "VideoSecurity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(13f, 5.66f)
                verticalLineTo(5.33f)
                lineToRelative(2.25f, -1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.44f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.44f)
                lineTo(15f, 10.66f)
                close()
                moveToRelative(-8f, 3.09f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.25f, 18f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.75f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _VideoSecurity20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSecurity20: ImageVector? = null
