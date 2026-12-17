package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentDismiss24: ImageVector
    get() {
        if (_DocumentDismiss24 != null) {
            return _DocumentDismiss24!!
        }
        _DocumentDismiss24 = ImageVector.Builder(
            name = "DocumentDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6.81f)
                arcTo(6.5f, 6.5f, 0f, false, false, 4f, 11.5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-7f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(2.48f, 3.73f)
                lineTo(7.2f, 17.5f)
                lineToRelative(1.77f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(6.5f, 18.22f)
                lineToRelative(-1.77f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.76f, -1.77f)
                lineToRelative(-1.76f, -1.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.77f, 1.76f)
                lineToRelative(1.77f, -1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.71f)
                close()
            }
        }.build()
        return _DocumentDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDismiss24: ImageVector? = null
