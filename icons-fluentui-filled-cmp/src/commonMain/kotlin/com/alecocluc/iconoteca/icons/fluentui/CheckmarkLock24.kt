package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkLock24: ImageVector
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
                arcTo(3.5f, 3.5f, 0f, false, false, 15f, 14f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 2.45f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.15f, 0.01f, 0.3f, 0.04f, 0.45f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
                close()
                moveToRelative(3.22f, 6.97f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
                moveToRelative(3.28f, 2.53f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.54f)
                curveToRelative(0.81f, 0.02f, 1.46f, 0.69f, 1.46f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                close()
                moveToRelative(-0.4f, 8.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.35f, -1.24f)
                arcToRelative(1f, 1f, 0f, true, false, -1.34f, 1.24f)
                close()
                moveTo(17.5f, 14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _CheckmarkLock24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkLock24: ImageVector? = null
