package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowAutofitContent24: ImageVector
    get() {
        if (_ArrowAutofitContent24 != null) {
            return _ArrowAutofitContent24!!
        }
        _ArrowAutofitContent24 = ImageVector.Builder(
            name = "ArrowAutofitContent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.19f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.74f, 0.06f, 1.05f)
                lineTo(5.4f, 6f)
                horizontalLineToRelative(2.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.4f)
                lineToRelative(0.66f, 0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 0.98f)
                lineToRelative(-1.75f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.98f)
                lineToRelative(1.75f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.07f)
                close()
                moveToRelative(11.95f, 1.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, -0.98f)
                lineToRelative(1.75f, 2f)
                curveToRelative(0.25f, 0.28f, 0.25f, 0.7f, 0f, 0.98f)
                lineToRelative(-1.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.66f, -0.76f)
                horizontalLineToRelative(-2.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.86f)
                lineToRelative(-0.66f, -0.76f)
                close()
                moveTo(6f, 15.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(5.75f, 11f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 13.75f)
                verticalLineToRelative(4f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 17.75f)
                verticalLineToRelative(-4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 11f)
                horizontalLineTo(5.75f)
                close()
                moveTo(4.5f, 13.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ArrowAutofitContent24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitContent24: ImageVector? = null
