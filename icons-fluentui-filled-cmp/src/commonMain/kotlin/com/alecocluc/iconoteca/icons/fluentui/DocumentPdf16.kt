package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPdf16: ImageVector
    get() {
        if (_DocumentPdf16 != null) {
            return _DocumentPdf16!!
        }
        _DocumentPdf16 = ImageVector.Builder(
            name = "DocumentPdf16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                close()
                moveTo(2f, 12f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(4f, -2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-0.5f, 4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 11f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                close()
                moveTo(9f, 4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2.09f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.32f, 0.09f, -0.5f)
                verticalLineTo(14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.24f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 9f)
                horizontalLineTo(9f)
                curveToRelative(-0.53f, 0f, -1f, 0.28f, -1.27f, 0.7f)
                arcTo(2.49f, 2.49f, 0f, false, false, 6f, 9f)
                horizontalLineTo(5f)
                curveToRelative(-0.38f, 0f, -0.73f, 0.15f, -1f, 0.38f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(4.75f, 0.5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                close()
            }
        }.build()
        return _DocumentPdf16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPdf16: ImageVector? = null
