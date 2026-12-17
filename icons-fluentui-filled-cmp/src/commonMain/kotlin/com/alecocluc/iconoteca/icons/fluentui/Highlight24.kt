package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Highlight24: ImageVector
    get() {
        if (_Highlight24 != null) {
            return _Highlight24!!
        }
        _Highlight24 = ImageVector.Builder(
            name = "Highlight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                curveTo(4.01f, 2f, 3f, 3f, 3f, 4.25f)
                verticalLineToRelative(3f)
                curveTo(3f, 8.49f, 4f, 9.5f, 5.25f, 9.5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3f)
                curveTo(21f, 3.01f, 20f, 2f, 18.75f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveTo(5f, 11.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9.5f)
                curveTo(6.01f, 14f, 5f, 13f, 5f, 11.75f)
                close()
                moveToRelative(2.5f, 3.75f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1.29f)
                curveToRelative(0f, 0.81f, -0.44f, 1.56f, -1.14f, 1.96f)
                lineToRelative(-0.15f, 0.08f)
                lineToRelative(-6.64f, 3.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -0.58f)
                verticalLineTo(15.5f)
                close()
            }
        }.build()
        return _Highlight24!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight24: ImageVector? = null
