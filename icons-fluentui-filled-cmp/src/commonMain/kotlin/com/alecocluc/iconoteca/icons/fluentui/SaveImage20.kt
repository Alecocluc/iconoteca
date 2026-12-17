package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveImage20: ImageVector
    get() {
        if (_SaveImage20 != null) {
            return _SaveImage20!!
        }
        _SaveImage20 = ImageVector.Builder(
            name = "SaveImage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(-5.5f)
                curveTo(5f, 9.67f, 5.67f, 9f, 6.5f, 9f)
                horizontalLineToRelative(10f)
                curveToRelative(0.17f, 0f, 0.34f, 0.01f, 0.5f, 0.04f)
                verticalLineTo(5.62f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.41f)
                lineTo(14.8f, 2.59f)
                arcTo(2f, 2f, 0f, false, false, 13.38f, 2f)
                horizontalLineTo(13f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 5.5f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.05f, 8f)
                arcTo(3.49f, 3.49f, 0f, false, false, 9f, 12.5f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3.55f)
                close()
                moveTo(12f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-3.03f, 3.03f)
                curveToRelative(-0.26f, -0.4f, -0.41f, -0.87f, -0.41f, -1.38f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-5.88f, 5.84f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(4f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.03f, 3.03f)
                close()
            }
        }.build()
        return _SaveImage20!!
    }

@Suppress("ObjectPropertyName")
private var _SaveImage20: ImageVector? = null
