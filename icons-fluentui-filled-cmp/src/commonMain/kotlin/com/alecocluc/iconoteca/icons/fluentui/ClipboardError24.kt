package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardError24: ImageVector
    get() {
        if (_ClipboardError24 != null) {
            return _ClipboardError24!!
        }
        _ClipboardError24 = ImageVector.Builder(
            name = "ClipboardError24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(5.25f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.81f, 22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveToRelative(3.5f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(9.25f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, 1.25f)
                close()
            }
        }.build()
        return _ClipboardError24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardError24: ImageVector? = null
