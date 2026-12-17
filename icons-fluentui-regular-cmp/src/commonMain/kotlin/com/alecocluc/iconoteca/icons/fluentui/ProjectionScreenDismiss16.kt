package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProjectionScreenDismiss16: ImageVector
    get() {
        if (_ProjectionScreenDismiss16 != null) {
            return _ProjectionScreenDismiss16!!
        }
        _ProjectionScreenDismiss16 = ImageVector.Builder(
            name = "ProjectionScreenDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10.5f, 4.79f)
                lineTo(9.35f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9.79f, 5.5f)
                lineTo(8.65f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(11.21f, 5.5f)
                lineToRelative(1.14f, -1.15f)
                close()
                moveTo(10.5f, 11f)
                curveToRelative(0.37f, 0f, 0.73f, -0.04f, 1.07f, -0.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(3.6f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, -0.58f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.12f, 0f, 0.23f, -0.01f, 0.34f, -0.04f)
                curveToRelative(0.22f, 0.03f, 0.44f, 0.04f, 0.66f, 0.04f)
                close()
            }
        }.build()
        return _ProjectionScreenDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreenDismiss16: ImageVector? = null
