package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkbox124: ImageVector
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
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.84f, -2.95f)
                lineToRelative(2.5f, -2f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.84f, -0.36f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(11.03f, 6.28f)
                lineToRelative(-6.75f, 6.75f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-2.75f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(10f, 14.44f)
                lineToRelative(6.22f, -6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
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
