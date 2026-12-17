package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitHeight28: ImageVector
    get() {
        if (_AutoFitHeight28 != null) {
            return _AutoFitHeight28!!
        }
        _AutoFitHeight28 = ImageVector.Builder(
            name = "AutoFitHeight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.1f, 23f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(14.1f)
                close()
                moveTo(13.37f, 7.22f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(3f, 3f)
                lineToRelative(0.07f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.4f)
                lineToRelative(-0.08f, -0.06f)
                lineTo(15f, 10.4f)
                verticalLineToRelative(7.18f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.33f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3f, -3f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.4f)
                lineToRelative(0.08f, 0.06f)
                lineTo(13f, 17.6f)
                verticalLineTo(10.4f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(3f, -3f)
                lineToRelative(0.07f, -0.07f)
                close()
                moveTo(21.1f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(14.1f)
                close()
            }
        }.build()
        return _AutoFitHeight28!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight28: ImageVector? = null
