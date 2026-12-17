package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircleWarning20: ImageVector
    get() {
        if (_CheckmarkCircleWarning20 != null) {
            return _CheckmarkCircleWarning20!!
        }
        _CheckmarkCircleWarning20 = ImageVector.Builder(
            name = "CheckmarkCircleWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 7.74f, 10.01f)
                lineToRelative(-0.45f, -0.9f)
                curveToRelative(-0.09f, -0.18f, -0.2f, -0.34f, -0.32f, -0.47f)
                arcToRelative(7f, 7f, 0f, true, false, -6.18f, 6.32f)
                lineTo(10.27f, 18f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                close()
                moveToRelative(3.36f, 5.65f)
                curveToRelative(0.17f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, 0.07f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.77f)
                lineToRelative(0.07f, 0.06f)
                lineTo(9f, 11.3f)
                lineToRelative(3.65f, -3.65f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(1.24f, 3.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(3.5f, 7f)
                arcTo(1f, 1f, 0f, false, true, 19f, 20f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.45f)
                lineToRelative(3.5f, -7f)
                close()
                moveTo(16f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _CheckmarkCircleWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircleWarning20: ImageVector? = null
