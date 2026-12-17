package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitWidthDotted24: ImageVector
    get() {
        if (_ArrowAutofitWidthDotted24 != null) {
            return _ArrowAutofitWidthDotted24!!
        }
        _ArrowAutofitWidthDotted24 = ImageVector.Builder(
            name = "ArrowAutofitWidthDotted24",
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
                lineTo(5.42f, 17f)
                lineToRelative(1.8f, 1.8f)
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
                lineTo(18.6f, 17f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(9f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -12f)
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
        return _ArrowAutofitWidthDotted24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidthDotted24: ImageVector? = null
