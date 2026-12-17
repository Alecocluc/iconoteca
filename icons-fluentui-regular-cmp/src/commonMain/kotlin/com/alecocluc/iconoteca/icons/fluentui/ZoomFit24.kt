package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomFit24: ImageVector
    get() {
        if (_ZoomFit24 != null) {
            return _ZoomFit24!!
        }
        _ZoomFit24 = ImageVector.Builder(
            name = "ZoomFit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.49f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0f)
                lineToRelative(2.2f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.04f, -1.09f)
                lineToRelative(-2.2f, -2.09f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.1f, 0f)
                lineTo(8.24f, 3.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 1.1f)
                lineToRelative(2.22f, -2.1f)
                close()
                moveTo(4.8f, 9.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.09f, -1.02f)
                lineToRelative(-2.1f, 2.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0.01f, 3.09f)
                lineToRelative(2.1f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, -1.03f)
                lineToRelative(-2.09f, -2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.03f)
                lineToRelative(2.1f, -2.23f)
                close()
                moveTo(20.3f, 8.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.09f, 1.04f)
                lineToRelative(2.1f, 2.2f)
                curveToRelative(0.27f, 0.3f, 0.27f, 0.75f, 0f, 1.04f)
                lineToRelative(-2.1f, 2.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.09f, 1.04f)
                lineToRelative(2.1f, -2.22f)
                curveToRelative(0.82f, -0.87f, 0.82f, -2.23f, 0f, -3.1f)
                lineToRelative(-2.1f, -2.2f)
                close()
                moveTo(15.77f, 20.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -1.09f)
                lineToRelative(-2.2f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0f)
                lineToRelative(-2.22f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 1.09f)
                lineToRelative(2.22f, 2.1f)
                curveToRelative(0.87f, 0.82f, 2.23f, 0.82f, 3.1f, 0f)
                lineToRelative(2.2f, -2.1f)
                close()
                moveTo(9.75f, 7f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7f, 9.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 17f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 14.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14.25f, 7f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(8.5f, 9.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _ZoomFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomFit24: ImageVector? = null
