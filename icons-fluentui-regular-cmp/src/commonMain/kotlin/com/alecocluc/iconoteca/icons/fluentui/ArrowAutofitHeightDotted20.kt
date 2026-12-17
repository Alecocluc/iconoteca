package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitHeightDotted20: ImageVector
    get() {
        if (_ArrowAutofitHeightDotted20 != null) {
            return _ArrowAutofitHeightDotted20!!
        }
        _ArrowAutofitHeightDotted20 = ImageVector.Builder(
            name = "ArrowAutofitHeightDotted20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.14f, 4.8f)
                lineTo(14.5f, 3.12f)
                lineToRelative(-1.64f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, -0.7f)
                lineToRelative(1.82f, -1.88f)
                curveToRelative(0.3f, -0.3f, 0.79f, -0.3f, 1.08f, 0f)
                lineToRelative(1.82f, 1.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.72f, 0.7f)
                close()
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(9.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                close()
                moveToRelative(-0.5f, -4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(1.64f, 6.2f)
                lineToRelative(-1.64f, 1.69f)
                lineToRelative(-1.64f, -1.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(1.82f, 1.88f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.08f, 0f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, -0.7f)
                close()
            }
        }.build()
        return _ArrowAutofitHeightDotted20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeightDotted20: ImageVector? = null
