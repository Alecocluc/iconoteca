package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connector16: ImageVector
    get() {
        if (_Connector16 != null) {
            return _Connector16!!
        }
        _Connector16 = ImageVector.Builder(
            name = "Connector16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.88f)
                lineToRelative(-0.95f, 1.9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, -0.22f)
                lineTo(6f, 5.38f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.08f, 0.02f, 0.15f, 0.05f, 0.22f)
                lineTo(6f, 7.62f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineTo(7.62f)
                lineToRelative(0.95f, -1.9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 5.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(8f, 9f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.22f)
                lineToRelative(0.95f, -1.9f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.38f)
                lineToRelative(0.95f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, 0.22f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.88f)
                lineToRelative(-0.95f, -1.9f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 8.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.22f)
                lineToRelative(-0.95f, 1.9f)
                verticalLineToRelative(1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(11f, 5f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Connector16!!
    }

@Suppress("ObjectPropertyName")
private var _Connector16: ImageVector? = null
