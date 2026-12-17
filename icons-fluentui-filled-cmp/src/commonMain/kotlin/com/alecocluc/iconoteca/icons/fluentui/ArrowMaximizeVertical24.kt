package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeVertical24: ImageVector
    get() {
        if (_ArrowMaximizeVertical24 != null) {
            return _ArrowMaximizeVertical24!!
        }
        _ArrowMaximizeVertical24 = ImageVector.Builder(
            name = "ArrowMaximizeVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.2f, 6.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-0.8f, -0.79f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(2.5f, -2.5f)
                arcTo(1f, 1f, 0f, false, true, 12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -0.3f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-0.8f, 0.79f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.59f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.19f, 0.19f, 0.44f, 0.29f, 0.7f, 0.29f)
            }
        }.build()
        return _ArrowMaximizeVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeVertical24: ImageVector? = null
