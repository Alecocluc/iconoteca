package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkLock24: ImageVector
    get() {
        if (_CheckmarkLock24 != null) {
            return _CheckmarkLock24!!
        }
        _CheckmarkLock24 = ImageVector.Builder(
            name = "CheckmarkLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.92f, 11.26f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.47f, -2.17f)
                arcTo(8.5f, 8.5f, 0f, true, false, 13f, 20.44f)
                verticalLineToRelative(1.06f)
                curveToRelative(0f, 0.15f, 0.01f, 0.3f, 0.04f, 0.45f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(8.49f, 10.48f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                lineToRelative(0.03f, 0.3f)
                curveToRelative(0.14f, 0.68f, 0.74f, 1.2f, 1.47f, 1.2f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, -1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.57f, -0.2f, -1.1f, -0.51f, -1.52f)
                close()
                moveToRelative(-2.38f, 7.44f)
                arcToRelative(1f, 1f, 0f, true, true, 0.78f, -1.84f)
                arcToRelative(1f, 1f, 0f, false, true, -0.78f, 1.84f)
                close()
                moveTo(17.5f, 14f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-6.75f, -0.56f)
                lineToRelative(4.47f, -4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.97f, 1.97f)
                close()
            }
        }.build()
        return _CheckmarkLock24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkLock24: ImageVector? = null
