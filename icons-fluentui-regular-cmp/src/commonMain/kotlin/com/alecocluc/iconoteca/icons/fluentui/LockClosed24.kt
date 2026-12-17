package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosed24: ImageVector
    get() {
        if (_LockClosed24 != null) {
            return _LockClosed24!!
        }
        _LockClosed24 = ImageVector.Builder(
            name = "LockClosed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(2.01f)
                curveToRelative(1.68f, 0.13f, 3f, 1.53f, 3f, 3.24f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3f, -3.24f)
                verticalLineTo(6f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveTo(7.25f, 9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(12f, 13.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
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
        return _LockClosed24!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed24: ImageVector? = null
