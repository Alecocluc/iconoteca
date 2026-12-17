package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedRibbon20: ImageVector
    get() {
        if (_LockClosedRibbon20 != null) {
            return _LockClosedRibbon20!!
        }
        _LockClosedRibbon20 = ImageVector.Builder(
            name = "LockClosedRibbon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 18.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(15f, 18f)
                lineToRelative(-1.2f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-2.04f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 4f, 0f)
                verticalLineToRelative(2.04f)
                close()
                moveTo(10f, 1f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.97f, 2.07f)
                arcTo(4f, 4f, 0f, false, false, 15f, 9f)
                horizontalLineToRelative(-0.09f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-7f)
                curveTo(5.67f, 8f, 5f, 8.67f, 5f, 9.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveToRelative(5f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(-5f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _LockClosedRibbon20!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedRibbon20: ImageVector? = null
