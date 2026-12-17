package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleLock32: ImageVector
    get() {
        if (_PeopleLock32 != null) {
            return _PeopleLock32!!
        }
        _PeopleLock32 = ImageVector.Builder(
            name = "PeopleLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 16.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(20f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-7f, -7f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, 1.15f)
                curveToRelative(-0.13f, 0.3f, -0.22f, 0.62f, -0.28f, 0.96f)
                curveToRelative(-0.42f, 0.1f, -0.81f, 0.26f, -1.17f, 0.48f)
                arcTo(1f, 1f, 0f, false, false, 16f, 19f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(20.29f)
                lineToRelative(0.08f, 0.4f)
                curveToRelative(0.1f, 0.35f, 0.28f, 0.82f, 0.65f, 1.29f)
                curveToRelative(0.7f, 0.9f, 2.25f, 2.02f, 5.77f, 2.02f)
                curveToRelative(2.15f, 0f, 3.56f, -0.42f, 4.5f, -0.95f)
                verticalLineToRelative(2.2f)
                curveToRelative(-1.16f, 0.46f, -2.63f, 0.75f, -4.5f, 0.75f)
                curveToRelative(-3.98f, 0f, -6.18f, -1.29f, -7.35f, -2.8f)
                arcTo(5.56f, 5.56f, 0f, false, true, 2f, 20.3f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(7f, 1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(20f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(23f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveTo(10.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(23f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _PeopleLock32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLock32: ImageVector? = null
