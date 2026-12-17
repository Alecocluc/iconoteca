package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockShield32: ImageVector
    get() {
        if (_LockShield32 != null) {
            return _LockShield32!!
        }
        _LockShield32 = ImageVector.Builder(
            name = "LockShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.3f, 15.77f)
                arcToRelative(1.08f, 1.08f, 0f, false, true, 1.4f, 0f)
                curveToRelative(0.95f, 0.88f, 2.76f, 2.3f, 4.99f, 2.58f)
                curveToRelative(0.44f, 0.06f, 0.81f, 0.4f, 0.81f, 0.8f)
                verticalLineToRelative(3.88f)
                curveToRelative(0f, 5.2f, -5.17f, 7.09f, -6.29f, 7.44f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.42f, 0f)
                curveToRelative(-1.12f, -0.35f, -6.29f, -2.24f, -6.29f, -7.44f)
                verticalLineToRelative(-3.87f)
                curveToRelative(0f, -0.42f, 0.37f, -0.75f, 0.81f, -0.8f)
                curveToRelative(2.23f, -0.3f, 4.04f, -1.7f, 4.98f, -2.6f)
                close()
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(3.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.96f, 3.84f)
                lineToRelative(-0.22f, -0.2f)
                lineToRelative(-0.19f, -0.15f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, -2.02f, -0.48f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21.5f, 13f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 15.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(6.48f)
                arcToRelative(8.8f, 8.8f, 0f, false, false, 1.5f, 2f)
                horizontalLineTo(10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 24.5f)
                verticalLineToRelative(-9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4f, -4.47f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveToRelative(0.18f, 16.26f)
                curveToRelative(-0.08f, 0.2f, -0.14f, 0.41f, -0.17f, 0.65f)
                lineToRelative(-0.01f, 0.25f)
                verticalLineToRelative(2.59f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0.18f, -3.5f)
                close()
                moveTo(16f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _LockShield32!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield32: ImageVector? = null
