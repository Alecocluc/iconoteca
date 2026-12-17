package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitWidth24: ImageVector
    get() {
        if (_ArrowAutofitWidth24 != null) {
            return _ArrowAutofitWidth24!!
        }
        _ArrowAutofitWidth24 = ImageVector.Builder(
            name = "ArrowAutofitWidth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 13.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-0.79f, 0.8f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.41f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(2.5f, -2.5f)
                close()
                moveToRelative(11f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 1.34f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(0.8f, -0.79f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(2.59f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveToRelative(0.7f, -9.8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 20f, 6.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _ArrowAutofitWidth24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidth24: ImageVector? = null
