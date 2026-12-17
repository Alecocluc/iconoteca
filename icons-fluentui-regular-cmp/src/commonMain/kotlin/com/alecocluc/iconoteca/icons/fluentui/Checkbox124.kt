package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkbox124: ImageVector
    get() {
        if (_Checkbox124 != null) {
            return _Checkbox124!!
        }
        _Checkbox124 = ImageVector.Builder(
            name = "Checkbox124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.64f, 0f, 1.24f, -0.19f, 1.75f, -0.51f)
                verticalLineToRelative(-1.66f)
                curveToRelative(-0.16f, 0.08f, -0.33f, 0.13f, -0.5f, 0.15f)
                curveToRelative(-0.33f, 0.32f, -0.76f, 0.52f, -1.25f, 0.52f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.16f)
                lineToRelative(0.66f, -0.53f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.84f, -0.36f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(11.03f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(10f, 14.44f)
                lineToRelative(-2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.75f, 2.75f)
                curveToRelative(0.29f, 0.29f, 0.76f, 0.29f, 1.06f, 0f)
                lineToRelative(6.75f, -6.75f)
                close()
                moveTo(21f, 14.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.12f)
                lineToRelative(-2.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.94f, 1.18f)
                lineToRelative(1.28f, -1.03f)
                verticalLineToRelative(4.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -0.7f)
                close()
            }
        }.build()
        return _Checkbox124!!
    }

@Suppress("ObjectPropertyName")
private var _Checkbox124: ImageVector? = null
