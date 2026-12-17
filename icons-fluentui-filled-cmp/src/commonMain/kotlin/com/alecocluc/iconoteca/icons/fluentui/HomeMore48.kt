package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeMore48: ImageVector
    get() {
        if (_HomeMore48 != null) {
            return _HomeMore48!!
        }
        _HomeMore48 = ImageVector.Builder(
            name = "HomeMore48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.6f, 5.86f)
                arcToRelative(3.78f, 3.78f, 0f, false, true, 4.8f, 0f)
                lineTo(39.56f, 16.6f)
                curveToRelative(0.9f, 0.73f, 1.43f, 1.85f, 1.43f, 3.03f)
                verticalLineTo(39.1f)
                arcTo(3.86f, 3.86f, 0f, false, true, 37.17f, 43f)
                horizontalLineTo(10.82f)
                arcTo(3.86f, 3.86f, 0f, false, true, 7f, 39.11f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -1.18f, 0.53f, -2.3f, 1.43f, -3.03f)
                lineTo(21.61f, 5.86f)
                close()
                moveTo(19.26f, 24.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(-7f, 7f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(-7f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
            }
        }.build()
        return _HomeMore48!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMore48: ImageVector? = null
