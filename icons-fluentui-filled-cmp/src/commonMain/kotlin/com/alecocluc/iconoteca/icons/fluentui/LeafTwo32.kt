package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafTwo32: ImageVector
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
                moveTo(5f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(9f, 9f, 0f, false, false, 6.28f, 8.58f)
                arcToRelative(12.04f, 12.04f, 0f, false, true, 1.32f, -8.57f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(2.06f, 2.05f)
                arcToRelative(11.99f, 11.99f, 0f, false, true, 7.11f, -4.15f)
                arcTo(8.98f, 8.98f, 0f, false, false, 11f, 3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(14.08f, 5.04f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, -6.82f, 16.29f)
                lineToRelative(-2.97f, 2.96f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(2.96f, -2.97f)
                arcTo(10f, 10f, 0f, false, false, 30f, 18f)
                verticalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.3f, 0f, -0.61f, 0.01f, -0.92f, 0.04f)
                close()
                moveToRelative(2.63f, 8.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-6.62f, 6.61f)
                curveToRelative(-0.52f, -0.41f, -1f, -0.89f, -1.41f, -1.41f)
                lineToRelative(6.61f, -6.62f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _LeafTwo32!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo32: ImageVector? = null
