package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LockShield16: ImageVector
    get() {
        if (_LockShield16 != null) {
            return _LockShield16!!
        }
        _LockShield16 = ImageVector.Builder(
            name = "LockShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.12f, 7.96f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.42f)
                curveToRelative(0.24f, 0.03f, 0.44f, 0.2f, 0.44f, 0.43f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(10.79f, 15.8f, 8f, 14.76f, 8f, 11.92f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveTo(8f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.95f, 1.57f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.2f, -0.16f)
                lineToRelative(-0.18f, -0.17f)
                lineToRelative(-0.11f, -0.1f)
                arcToRelative(1.58f, 1.58f, 0f, false, false, -1.92f, 0f)
                lineToRelative(-0.11f, 0.1f)
                curveToRelative(-0.43f, 0.41f, -1.15f, 0.95f, -1.96f, 1.12f)
                lineToRelative(-0.27f, 0.04f)
                curveToRelative(-0.53f, 0.11f, -1.12f, 0.54f, -1.2f, 1.26f)
                verticalLineToRelative(2.26f)
                curveToRelative(0f, 1.32f, 0.48f, 2.33f, 1.1f, 3.08f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _LockShield16!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield16: ImageVector? = null
