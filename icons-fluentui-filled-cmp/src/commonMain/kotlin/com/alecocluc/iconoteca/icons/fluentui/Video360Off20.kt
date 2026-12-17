package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video360Off20: ImageVector
    get() {
        if (_Video360Off20 != null) {
            return _Video360Off20!!
        }
        _Video360Off20 = ImageVector.Builder(
            name = "Video360Off20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.18f, 1.19f)
                arcTo(1.7f, 1.7f, 0f, false, false, 2f, 5.7f)
                verticalLineToRelative(8.6f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, 1.97f, 1.68f)
                arcToRelative(37.94f, 37.94f, 0f, false, true, 11.17f, -0.13f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(14f, 14.7f)
                lineToRelative(-0.99f, -0.09f)
                verticalLineToRelative(-0.9f)
                lineToRelative(1f, 1f)
                close()
                moveToRelative(-1.99f, -2f)
                verticalLineToRelative(1.85f)
                arcToRelative(38.84f, 38.84f, 0f, false, false, -4f, 0f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.3f)
                lineToRelative(1.7f, 1.7f)
                close()
                moveToRelative(-8f, 2.26f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.61f)
                curveToRelative(-1f, 0.08f, -2f, 0.2f, -3f, 0.35f)
                close()
                moveTo(5.5f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(8.62f, 1f)
                lineTo(6.46f, 4.34f)
                curveToRelative(3.19f, 0.3f, 6.4f, 0.2f, 9.57f, -0.32f)
                arcTo(1.7f, 1.7f, 0f, false, true, 18f, 5.7f)
                verticalLineToRelative(8.6f)
                curveToRelative(0f, 0.44f, -0.17f, 0.84f, -0.44f, 1.14f)
                lineTo(16f, 13.88f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.88f)
                close()
                moveToRelative(0.38f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Video360Off20!!
    }

@Suppress("ObjectPropertyName")
private var _Video360Off20: ImageVector? = null
