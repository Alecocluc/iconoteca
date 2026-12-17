package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ZoomFit24: ImageVector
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
                moveTo(12.52f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0f)
                lineTo(9.27f, 4.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.03f, -1.09f)
                lineToRelative(2.22f, -2.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.1f, 0.01f)
                lineToRelative(2.2f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.03f, 1.08f)
                lineToRelative(-2.21f, -2.1f)
                close()
                moveTo(4.77f, 8.2f)
                curveToRelative(0.3f, 0.29f, 0.32f, 0.76f, 0.03f, 1.06f)
                lineTo(2.7f, 11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.01f, 1.03f)
                lineToRelative(2.1f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, 1.04f)
                lineToRelative(-2.09f, -2.21f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.1f)
                lineToRelative(2.1f, -2.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.04f)
                close()
                moveToRelative(14.46f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.03f)
                lineToRelative(2.1f, 2.22f)
                curveToRelative(0.82f, 0.86f, 0.82f, 2.22f, 0f, 3.1f)
                lineToRelative(-2.1f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.09f, -1.03f)
                lineToRelative(2.1f, -2.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.03f)
                lineToRelative(-2.1f, -2.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.03f, -1.07f)
                close()
                moveToRelative(-3.44f, 11.02f)
                curveToRelative(0.29f, 0.3f, 0.28f, 0.77f, -0.02f, 1.06f)
                lineToRelative(-2.22f, 2.1f)
                curveToRelative(-0.86f, 0.82f, -2.22f, 0.82f, -3.1f, 0f)
                lineToRelative(-2.2f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, -1.1f)
                lineToRelative(2.22f, 2.1f)
                curveToRelative(0.29f, 0.28f, 0.74f, 0.28f, 1.03f, 0f)
                lineToRelative(2.21f, -2.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.03f)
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
            }
        }.build()
        return _ZoomFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomFit24: ImageVector? = null
