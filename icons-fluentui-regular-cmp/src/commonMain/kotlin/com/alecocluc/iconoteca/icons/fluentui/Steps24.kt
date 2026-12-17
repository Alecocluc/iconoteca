package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Steps24: ImageVector
    get() {
        if (_Steps24 != null) {
            return _Steps24!!
        }
        _Steps24 = ImageVector.Builder(
            name = "Steps24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.38f)
                curveToRelative(0f, -0.76f, 0.62f, -1.38f, 1.38f, -1.38f)
                horizontalLineToRelative(3.74f)
                curveToRelative(0.76f, 0f, 1.38f, 0.62f, 1.38f, 1.38f)
                verticalLineTo(9f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.63f)
                curveToRelative(0f, 0.75f, -0.62f, 1.37f, -1.38f, 1.37f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(3.63f)
                curveToRelative(0f, 0.75f, -0.62f, 1.37f, -1.38f, 1.37f)
                horizontalLineTo(3.5f)
                verticalLineTo(17f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.37f)
                curveToRelative(-0.75f, 0f, -1.37f, -0.62f, -1.37f, -1.38f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.75f, 0.62f, -1.37f, 1.38f, -1.37f)
                horizontalLineTo(7f)
                verticalLineTo(8.37f)
                curveTo(7f, 7.63f, 7.62f, 7f, 8.38f, 7f)
                horizontalLineTo(12f)
                verticalLineTo(3.37f)
                close()
                moveTo(16.38f, 10f)
                curveToRelative(-0.76f, 0f, -1.38f, 0.62f, -1.38f, 1.38f)
                verticalLineTo(15f)
                horizontalLineToRelative(-3.63f)
                curveToRelative(-0.75f, 0f, -1.37f, 0.62f, -1.37f, 1.38f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.75f, 0.62f, 1.37f, 1.38f, 1.37f)
                horizontalLineToRelative(6.87f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-6.88f)
                curveToRelative(0f, -0.75f, -0.62f, -1.37f, -1.38f, -1.37f)
                horizontalLineToRelative(-3.75f)
                close()
                moveToRelative(0.12f, 5.13f)
                verticalLineTo(11.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(3.63f)
                curveToRelative(0.75f, 0f, 1.37f, -0.62f, 1.37f, -1.38f)
                close()
            }
        }.build()
        return _Steps24!!
    }

@Suppress("ObjectPropertyName")
private var _Steps24: ImageVector? = null
