package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fireplace32: ImageVector
    get() {
        if (_Fireplace32 != null) {
            return _Fireplace32!!
        }
        _Fireplace32 = ImageVector.Builder(
            name = "Fireplace32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(14f)
                close()
                moveTo(16f, 4f)
                arcTo(10f, 10f, 0f, false, false, 6f, 14f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5.28f)
                arcToRelative(6.68f, 6.68f, 0f, false, true, -1.78f, -4.53f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 1.63f, -5.03f)
                arcToRelative(5.38f, 5.38f, 0f, false, true, 0.32f, -0.37f)
                lineToRelative(0.02f, -0.02f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 1.14f, -0.2f)
                curveToRelative(0.52f, 0.25f, 0.86f, 0.36f, 1.07f, 0.4f)
                curveToRelative(0.03f, -0.17f, 0.04f, -0.38f, 0.06f, -0.7f)
                verticalLineToRelative(-0.08f)
                curveToRelative(0.03f, -0.63f, 0.08f, -1.57f, 0.49f, -2.4f)
                curveToRelative(0.47f, -0.98f, 1.36f, -1.72f, 2.82f, -2.03f)
                arcToRelative(1f, 1f, 0f, false, true, 1.2f, 0.98f)
                curveToRelative(0f, 2.01f, 0.88f, 3.26f, 1.9f, 4.56f)
                lineToRelative(0.26f, 0.3f)
                curveToRelative(0.95f, 1.19f, 2.08f, 2.6f, 2.08f, 4.61f)
                curveToRelative(0f, 1.66f, -0.63f, 3.3f, -1.77f, 4.53f)
                horizontalLineTo(26f)
                verticalLineToRelative(-9f)
                arcTo(10f, 10f, 0f, false, false, 16f, 4f)
                close()
                moveTo(2f, 28f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Fireplace32!!
    }

@Suppress("ObjectPropertyName")
private var _Fireplace32: ImageVector? = null
