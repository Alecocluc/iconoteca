package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafTwo32: ImageVector
    get() {
        if (_LeafTwo32 != null) {
            return _LeafTwo32!!
        }
        _LeafTwo32 = ImageVector.Builder(
            name = "LeafTwo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.45f, 20.98f)
                curveToRelative(0.39f, 1.24f, 1f, 2.37f, 1.8f, 3.35f)
                lineTo(9.3f, 27.29f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(2.96f, -2.97f)
                arcTo(10f, 10f, 0f, false, false, 30f, 18f)
                verticalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.3f, 0f, -0.61f, 0.01f, -0.92f, 0.04f)
                arcTo(9f, 9f, 0f, false, false, 11f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(9f, 9f, 0f, false, false, 8.45f, 8.98f)
                close()
                moveTo(4f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(7f, 7f, 0f, false, true, 6.03f, 3.45f)
                curveToRelative(-1.93f, 0.6f, -3.62f, 1.77f, -4.85f, 3.32f)
                lineTo(8.71f, 8.29f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -1.03f, 5.45f)
                arcTo(7f, 7f, 0f, false, true, 4f, 12f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, 20f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -4.9f, -1.68f)
                lineToRelative(6.6f, -6.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-6.62f, 6.62f)
                arcTo(8f, 8f, 0f, false, true, 20f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.99f)
                verticalLineToRelative(7f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                close()
            }
        }.build()
        return _LeafTwo32!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo32: ImageVector? = null
