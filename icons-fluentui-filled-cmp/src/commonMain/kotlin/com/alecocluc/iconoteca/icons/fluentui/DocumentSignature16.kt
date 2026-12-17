package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSignature16: ImageVector
    get() {
        if (_DocumentSignature16 != null) {
            return _DocumentSignature16!!
        }
        _DocumentSignature16 = ImageVector.Builder(
            name = "DocumentSignature16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.44f)
                lineToRelative(-1.67f, 1.67f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.84f)
                lineToRelative(-1.5f, 0.37f)
                curveToRelative(-0.9f, 0.23f, -1.74f, -0.22f, -2.13f, -0.94f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                lineToRelative(0.06f, -0.35f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineTo(9.94f, 6f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                close()
                moveToRelative(1f, -3.25f)
                lineToRelative(2.85f, 2.85f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(1.25f)
                close()
                moveTo(7.98f, 9.38f)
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
        return _DocumentSignature16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature16: ImageVector? = null
