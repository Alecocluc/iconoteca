package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSignature20: ImageVector
    get() {
        if (_DocumentSignature20 != null) {
            return _DocumentSignature20!!
        }
        _DocumentSignature20 = ImageVector.Builder(
            name = "DocumentSignature20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.44f)
                lineToRelative(-1.67f, 1.67f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.84f)
                lineToRelative(-1.5f, 0.37f)
                curveToRelative(-0.9f, 0.23f, -1.74f, -0.22f, -2.13f, -0.94f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(9f)
                lineToRelative(0.06f, -0.35f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineTo(13.94f, 8f)
                horizontalLineTo(11.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(5.36f, 0.11f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, -0.26f, 0.23f)
                lineToRelative(-0.16f, 0.16f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.25f)
                lineToRelative(4.36f, 4.36f)
                close()
                moveToRelative(-4.38f, 5.77f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _DocumentSignature20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature20: ImageVector? = null
