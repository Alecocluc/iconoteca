package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Beaker20: ImageVector
    get() {
        if (_Beaker20 != null) {
            return _Beaker20!!
        }
        _Beaker20 = ImageVector.Builder(
            name = "Beaker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.68f)
                curveToRelative(0f, 0.58f, 0.15f, 1.15f, 0.42f, 1.66f)
                lineToRelative(2.4f, 4.45f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 17f)
                horizontalLineToRelative(-9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.21f)
                lineToRelative(2.4f, -4.44f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.41f, -1.66f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveTo(8f, 4f)
                verticalLineToRelative(4.69f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.54f, 2.13f)
                lineTo(6.82f, 12f)
                horizontalLineToRelative(6.36f)
                lineToRelative(-0.64f, -1.18f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12f, 8.68f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveToRelative(5.72f, 9f)
                horizontalLineTo(6.28f)
                lineToRelative(-1.22f, 2.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.74f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, -0.74f)
                lineTo(13.72f, 13f)
                close()
            }
        }.build()
        return _Beaker20!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker20: ImageVector? = null
