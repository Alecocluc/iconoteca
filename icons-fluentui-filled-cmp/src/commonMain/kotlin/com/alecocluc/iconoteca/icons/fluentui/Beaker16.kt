package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Beaker16: ImageVector
    get() {
        if (_Beaker16 != null) {
            return _Beaker16!!
        }
        _Beaker16 = ImageVector.Builder(
            name = "Beaker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.44f, -0.12f, 0.88f, -0.34f, 1.26f)
                lineTo(5.05f, 9f)
                horizontalLineToRelative(5.9f)
                lineToRelative(-0.6f, -1.05f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 6.69f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5.54f, 7f)
                horizontalLineTo(4.46f)
                lineToRelative(-1.01f, 1.74f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.75f, 14f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.26f)
                lineTo(11.54f, 10f)
                close()
            }
        }.build()
        return _Beaker16!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker16: ImageVector? = null
