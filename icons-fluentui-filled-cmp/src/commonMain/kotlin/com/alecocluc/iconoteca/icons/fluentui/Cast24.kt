package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cast24: ImageVector
    get() {
        if (_Cast24 != null) {
            return _Cast24!!
        }
        _Cast24 = ImageVector.Builder(
            name = "Cast24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 4f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(22f, 5.01f, 21f, 4f, 19.75f, 4f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(1.5f, 5f)
                curveToRelative(4f, 0f, 7.25f, 3.24f, 7.25f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(5f, 12.74f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2.34f, 0f, 4.24f, 1.9f, 4.24f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.74f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(7f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _Cast24!!
    }

@Suppress("ObjectPropertyName")
private var _Cast24: ImageVector? = null
