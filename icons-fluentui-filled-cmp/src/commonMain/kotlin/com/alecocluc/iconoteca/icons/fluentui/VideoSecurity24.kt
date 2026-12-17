package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSecurity24: ImageVector
    get() {
        if (_VideoSecurity24 != null) {
            return _VideoSecurity24!!
        }
        _VideoSecurity24 = ImageVector.Builder(
            name = "VideoSecurity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(8.5f)
                curveTo(15.55f, 3f, 17f, 4.46f, 17f, 6.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 12.75f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(21.62f, 3.6f)
                curveToRelative(0.23f, 0.13f, 0.38f, 0.38f, 0.38f, 0.65f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, 0.64f)
                lineTo(18f, 13.67f)
                verticalLineTo(5.33f)
                lineToRelative(2.86f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, -0.01f)
                close()
                moveTo(8.14f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.39f, 1.75f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.6f)
                curveToRelative(0f, 0.5f, 0.4f, 0.9f, 0.9f, 0.9f)
                horizontalLineToRelative(1.94f)
                curveToRelative(3f, 0f, 5.51f, -2.15f, 6.05f, -5f)
                horizontalLineTo(8.14f)
                close()
            }
        }.build()
        return _VideoSecurity24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSecurity24: ImageVector? = null
