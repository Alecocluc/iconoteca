package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ResizeImage20: ImageVector
    get() {
        if (_ResizeImage20 != null) {
            return _ResizeImage20!!
        }
        _ResizeImage20 = ImageVector.Builder(
            name = "ResizeImage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(6.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                curveTo(18f, 3.45f, 16.54f, 2f, 14.75f, 2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(18f, 11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-3f)
                close()
                moveTo(1f, 12.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 10f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(1.4f, 17.88f)
                curveTo(1.15f, 17.48f, 1f, 17f, 1f, 16.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-5.88f, 5.84f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(4f)
                curveToRelative(0.51f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(2.12f, 18.6f)
                close()
            }
        }.build()
        return _ResizeImage20!!
    }

@Suppress("ObjectPropertyName")
private var _ResizeImage20: ImageVector? = null
