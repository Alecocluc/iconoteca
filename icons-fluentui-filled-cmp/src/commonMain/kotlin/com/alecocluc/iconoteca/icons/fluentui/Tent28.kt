package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tent28: ImageVector
    get() {
        if (_Tent28 != null) {
            return _Tent28!!
        }
        _Tent28 = ImageVector.Builder(
            name = "Tent28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.6f, 3.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.15f, 0f)
                curveToRelative(-1.8f, 2.15f, -5.34f, 4.71f, -7.37f, 5.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.38f, 0.55f)
                lineTo(4.06f, 21.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.26f)
                lineTo(22.35f, 9.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.38f, -0.55f)
                curveToRelative(-2.03f, -1.14f, -5.57f, -3.7f, -7.37f, -5.85f)
                close()
                moveTo(10.27f, 21.5f)
                arcTo(28.31f, 28.31f, 0f, false, false, 14f, 13.6f)
                arcToRelative(29.27f, 29.27f, 0f, false, false, 3.73f, 7.9f)
                horizontalLineToRelative(-7.46f)
                close()
            }
        }.build()
        return _Tent28!!
    }

@Suppress("ObjectPropertyName")
private var _Tent28: ImageVector? = null
