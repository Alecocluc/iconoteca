package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitHeightDotted24: ImageVector
    get() {
        if (_ArrowAutofitHeightDotted24 != null) {
            return _ArrowAutofitHeightDotted24!!
        }
        _ArrowAutofitHeightDotted24 = ImageVector.Builder(
            name = "ArrowAutofitHeightDotted24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.8f, 16.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(1.8f, 1.79f)
                lineToRelative(1.8f, -1.8f)
                close()
                moveTo(11f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 17.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(11f)
                close()
                moveToRelative(6f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-0.63f, -3.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineTo(17f, 5.4f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(2.5f, -2.5f)
                lineToRelative(0.07f, -0.07f)
                close()
            }
        }.build()
        return _ArrowAutofitHeightDotted24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeightDotted24: ImageVector? = null
