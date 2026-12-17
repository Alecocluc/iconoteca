package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditLineHorizontal328: ImageVector
    get() {
        if (_EditLineHorizontal328 != null) {
            return _EditLineHorizontal328!!
        }
        _EditLineHorizontal328 = ImageVector.Builder(
            name = "EditLineHorizontal328",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 11.31f)
                lineTo(10.06f, 23.5f)
                curveToRelative(-0.44f, 0.44f, -0.98f, 0.76f, -1.58f, 0.93f)
                lineToRelative(-5.53f, 1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.54f, -5.53f)
                curveToRelative(0.17f, -0.6f, 0.5f, -1.14f, 0.93f, -1.58f)
                lineTo(16.7f, 5.75f)
                lineToRelative(5.56f, 5.56f)
                close()
                moveTo(6.52f, 14.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.27f)
                lineToRelative(-1.5f, 1.5f)
                close()
                moveTo(19.3f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 5.56f, 5.56f)
                lineToRelative(-1.54f, 1.54f)
                lineToRelative(-5.56f, -5.56f)
                lineToRelative(1.54f, -1.54f)
                close()
                moveTo(11.52f, 9.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.27f)
                lineToRelative(-1.5f, 1.5f)
                close()
                moveTo(17.75f, 3f)
                curveToRelative(0.08f, 0f, 0.16f, 0.02f, 0.23f, 0.04f)
                lineTo(16.52f, 4.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(15f)
                close()
            }
        }.build()
        return _EditLineHorizontal328!!
    }

@Suppress("ObjectPropertyName")
private var _EditLineHorizontal328: ImageVector? = null
