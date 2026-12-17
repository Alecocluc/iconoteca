package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WarningLockOpen16: ImageVector
    get() {
        if (_WarningLockOpen16 != null) {
            return _WarningLockOpen16!!
        }
        _WarningLockOpen16 = ImageVector.Builder(
            name = "WarningLockOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-2.5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(4.82f, 1.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.36f, 0f)
                lineToRelative(3f, 5.34f)
                curveToRelative(-0.28f, 0.21f, -0.52f, 0.47f, -0.71f, 0.77f)
                lineTo(8.3f, 1.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.62f, 0f)
                lineToRelative(-4.5f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.5f, 12f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 0.32f, 9.28f)
                lineToRelative(4.5f, -8f)
                close()
                moveTo(7f, 8.5f)
                arcTo(0.75f, 0.75f, 0f, true, true, 7f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(7f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _WarningLockOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _WarningLockOpen16: ImageVector? = null
