package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitHeight32: ImageVector
    get() {
        if (_AutoFitHeight32 != null) {
            return _AutoFitHeight32!!
        }
        _AutoFitHeight32 = ImageVector.Builder(
            name = "AutoFitHeight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 27f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveTo(16f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(4f, 4f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.4f)
                lineToRelative(-0.08f, -0.06f)
                lineTo(17f, 10.4f)
                verticalLineTo(21.6f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.33f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-4f, -4f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.4f)
                lineToRelative(0.08f, 0.06f)
                lineTo(15f, 21.6f)
                verticalLineTo(10.4f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.06f)
                arcTo(1f, 1f, 0f, false, true, 16f, 7f)
                close()
                moveToRelative(9f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
            }
        }.build()
        return _AutoFitHeight32!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight32: ImageVector? = null
