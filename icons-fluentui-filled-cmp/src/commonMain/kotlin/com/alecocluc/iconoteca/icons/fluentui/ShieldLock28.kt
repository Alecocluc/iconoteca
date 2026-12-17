package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldLock28: ImageVector
    get() {
        if (_ShieldLock28 != null) {
            return _ShieldLock28!!
        }
        _ShieldLock28 = ImageVector.Builder(
            name = "ShieldLock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.56f, 2.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, 0f)
                arcToRelative(20.3f, 20.3f, 0f, false, false, 3.9f, 2.04f)
                curveToRelative(1.8f, 0.73f, 3.92f, 1.32f, 5.9f, 1.32f)
                curveToRelative(0.42f, 0f, 0.76f, 0.34f, 0.76f, 0.75f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.32f, -0.02f, 0.64f, -0.06f, 0.96f)
                arcTo(4f, 4f, 0f, false, false, 17.5f, 17f)
                verticalLineToRelative(0.04f)
                arcTo(3f, 3f, 0f, false, false, 15f, 20f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.26f, 0.03f, 0.5f, 0.1f, 0.74f)
                curveToRelative(-0.34f, 0.1f, -0.66f, 0.18f, -0.97f, 0.24f)
                lineTo(14f, 26f)
                lineToRelative(-0.13f, -0.02f)
                curveToRelative(-2.2f, -0.39f, -4.9f, -1.92f, -7.03f, -4.03f)
                curveTo(4.7f, 19.85f, 3f, 17.03f, 3f, 14f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2f, 0f, 4.1f, -0.59f, 5.91f, -1.32f)
                arcToRelative(20.3f, 20.3f, 0f, false, false, 3.9f, -2.04f)
                close()
                moveTo(18.5f, 18f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(3f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
            }
        }.build()
        return _ShieldLock28!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock28: ImageVector? = null
