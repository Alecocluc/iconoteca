package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockShield24: ImageVector
    get() {
        if (_LockShield24 != null) {
            return _LockShield24!!
        }
        _LockShield24 = ImageVector.Builder(
            name = "LockShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.01f, 12.2f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.98f, 0f)
                curveToRelative(0.65f, 0.65f, 1.9f, 1.68f, 3.45f, 1.9f)
                curveToRelative(0.3f, 0.04f, 0.56f, 0.28f, 0.56f, 0.58f)
                verticalLineToRelative(2.84f)
                curveToRelative(0f, 3.82f, -3.58f, 5.2f, -4.35f, 5.46f)
                curveToRelative(-0.1f, 0.03f, -0.2f, 0.03f, -0.3f, 0f)
                curveToRelative(-0.77f, -0.26f, -4.35f, -1.64f, -4.35f, -5.46f)
                verticalLineToRelative(-2.84f)
                curveToRelative(0f, -0.3f, 0.25f, -0.54f, 0.56f, -0.59f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, 3.45f, -1.9f)
                close()
                moveTo(12f, 1f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(2.01f)
                curveToRelative(1.68f, 0.13f, 3f, 1.53f, 3f, 3.24f)
                verticalLineToRelative(0.53f)
                curveToRelative(-0.12f, -0.1f, -0.22f, -0.2f, -0.31f, -0.3f)
                curveToRelative(-0.33f, -0.32f, -0.77f, -0.48f, -1.21f, -0.48f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.73f, -1.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.48f)
                curveToRelative(0.3f, 0.54f, 0.67f, 1.04f, 1.13f, 1.5f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3f, -3.24f)
                verticalLineTo(6f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(0f, 12.75f)
                curveToRelative(0.44f, 0f, 0.82f, 0.22f, 1.04f, 0.56f)
                curveToRelative(-0.02f, 0.12f, -0.04f, 0.24f, -0.04f, 0.38f)
                verticalLineToRelative(1.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.25f, -0.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(12f, 2.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12f, 2.5f)
                close()
            }
        }.build()
        return _LockShield24!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield24: ImageVector? = null
