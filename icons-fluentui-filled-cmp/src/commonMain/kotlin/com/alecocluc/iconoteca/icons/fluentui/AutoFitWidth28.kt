package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitWidth28: ImageVector
    get() {
        if (_AutoFitWidth28 != null) {
            return _AutoFitWidth28!!
        }
        _AutoFitWidth28 = ImageVector.Builder(
            name = "AutoFitWidth28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.9f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.9f)
                arcTo(1f, 1f, 0f, false, true, 4f, 6f)
                close()
                moveToRelative(20f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.9f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.9f)
                close()
                moveToRelative(-7.7f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.33f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-3f, 3f)
                lineToRelative(-0.08f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.41f)
                lineToRelative(0.06f, -0.08f)
                lineTo(17.6f, 15f)
                horizontalLineTo(10.4f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-3f, -3f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, -1.34f)
                lineToRelative(3f, -3f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.41f)
                lineToRelative(-0.06f, 0.08f)
                lineTo(10.4f, 13f)
                horizontalLineToRelative(7.18f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _AutoFitWidth28!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth28: ImageVector? = null
