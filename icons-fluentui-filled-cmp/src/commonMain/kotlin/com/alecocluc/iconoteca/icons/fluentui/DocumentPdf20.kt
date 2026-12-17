package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPdf20: ImageVector
    get() {
        if (_DocumentPdf20 != null) {
            return _DocumentPdf20!!
        }
        _DocumentPdf20 = ImageVector.Builder(
            name = "DocumentPdf20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(-1f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(6f, -3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-1f, 5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(7.1f, -4.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.98f)
                lineTo(14f, 13f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                lineToRelative(0.1f, 0.01f)
                close()
                moveTo(10f, 6.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.32f, 0.09f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.02f, -2.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14f, 11f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.37f, 0.89f)
                arcTo(2.99f, 2.99f, 0f, false, false, 8f, 11f)
                horizontalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.32f, 0.8f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 11.1f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(5.75f, 0.5f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                close()
            }
        }.build()
        return _DocumentPdf20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPdf20: ImageVector? = null
